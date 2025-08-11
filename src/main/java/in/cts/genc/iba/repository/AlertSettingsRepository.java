package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.AlertSettings;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AlertSettingsRepository extends JpaRepository<AlertSettings, String> {
    
    Optional<AlertSettings> findByUser(Users user);
    
    Optional<AlertSettings> findByUserUsername(String username);
}
