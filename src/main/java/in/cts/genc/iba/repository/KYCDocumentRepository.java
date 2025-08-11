package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.KYCDocument;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.enums.KYCStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KYCDocumentRepository extends JpaRepository<KYCDocument, String> {
    
    List<KYCDocument> findByUserOrderByCreatedAtDesc(Users user);
    
    List<KYCDocument> findByUserAndVerificationStatus(Users user, KYCStatus status);
    
    Optional<KYCDocument> findByUserAndDocumentType(Users user, String documentType);
    
    List<KYCDocument> findByVerificationStatus(KYCStatus status);
    
    boolean existsByUserAndDocumentTypeAndVerificationStatus(Users user, String documentType, KYCStatus status);
}
