package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.otp.SendOtpRequest;
import in.cts.genc.iba.dto.otp.SendOtpResponse;
import in.cts.genc.iba.dto.otp.ValidateOtpRequest;
import in.cts.genc.iba.dto.otp.ValidateOtpResponse;
import in.cts.genc.iba.entity.Otp;
import in.cts.genc.iba.enums.OtpPurpose;
import in.cts.genc.iba.exception.InvalidOtpException;
import in.cts.genc.iba.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;
    private final JavaMailSender mailSender;

    public SendOtpResponse sendOtp(SendOtpRequest request) {
        String otpCode = String.format("%06d", new Random().nextInt(999999));
        UUID otpId = UUID.randomUUID();

        Otp otp = Otp.builder()
                .id(otpId.toString())
                .email(request.getEmail())
                .otpCode(otpCode)
                .purpose(request.getPurpose())
                .createdAt(LocalDateTime.now())
                .used(false)
                .build();

        otpRepository.save(otp);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(request.getEmail());
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otpCode + ". It will expire in 5 minutes.");
        mailSender.send(message);

        return SendOtpResponse.builder()
                .otpId(otpId.toString())
                .message("OTP sent to " + request.getEmail())
                .build();
    }

    public ValidateOtpResponse validateOtp(ValidateOtpRequest request) {
        Otp otp = otpRepository.findById(request.getOtpId())
                .orElseThrow(() -> new InvalidOtpException("Invalid OTP ID"));

        if (otp.isUsed()) {
            throw new InvalidOtpException("OTP already used");
        }

        if (!otp.getOtpCode().equals(request.getOtpCode())) {
            throw new InvalidOtpException("Incorrect OTP");
        }

        if (otp.getCreatedAt().plusMinutes(5).isBefore(LocalDateTime.now())) {
            throw new InvalidOtpException("OTP expired");
        }

        otp.setUsed(true);
        otpRepository.save(otp);

        return ValidateOtpResponse.builder()
                .valid(true)
                .message("OTP validated successfully")
                .build();
    }
}
