package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.UserProfile;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProfileRepository extends JpaRepository<UserProfile, String> {
    
    Optional<UserProfile> findByUser(Users user);
    
    Optional<UserProfile> findByUserUsername(String username);
    
    boolean existsByPhoneNumber(String phoneNumber);
    
    Optional<UserProfile> findByPhoneNumber(String phoneNumber);
}
