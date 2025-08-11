package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.Otp;
import in.cts.genc.iba.enums.OtpPurpose;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<Otp, String> {
   
}
