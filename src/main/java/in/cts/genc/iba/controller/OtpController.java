package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.otp.*;
import in.cts.genc.iba.service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController {

    private final OtpService otpService;

    @PostMapping("/send")
    public ResponseEntity<SendOtpResponse> sendOtp(@RequestBody @Valid SendOtpRequest request) {
        return ResponseEntity.ok(otpService.sendOtp(request));
    }

    @PostMapping("/validate")
    public ResponseEntity<ValidateOtpResponse> validateOtp(@RequestBody @Valid ValidateOtpRequest request) {
        return ResponseEntity.ok(otpService.validateOtp(request));
    }
}
