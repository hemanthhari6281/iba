package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.SecurityQuestion;
import in.cts.genc.iba.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SecurityQuestionRepository extends JpaRepository<SecurityQuestion, String> {
    
    List<SecurityQuestion> findByUserAndIsActiveTrueOrderByQuestionOrder(Users user);
    
    List<SecurityQuestion> findByUserOrderByQuestionOrder(Users user);
    
    long countByUserAndIsActiveTrue(Users user);
}
