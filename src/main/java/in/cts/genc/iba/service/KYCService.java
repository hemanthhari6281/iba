package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.kyc.KYCDocumentRequest;
import in.cts.genc.iba.dto.kyc.KYCDocumentResponse;
import in.cts.genc.iba.entity.KYCDocument;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.enums.KYCStatus;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.exception.ValidationException;
import in.cts.genc.iba.repository.KYCDocumentRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class KYCService {

    private final KYCDocumentRepository kycDocumentRepository;
    private final UsersRepository usersRepository;

    public List<KYCDocumentResponse> getUserKYCDocuments() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<KYCDocument> documents = kycDocumentRepository.findByUserOrderByCreatedAtDesc(user);
        
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public KYCDocumentResponse submitKYCDocument(KYCDocumentRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        // Check if document type already exists and is approved
        if (kycDocumentRepository.existsByUserAndDocumentTypeAndVerificationStatus(
                user, request.getDocumentType(), KYCStatus.APPROVED)) {
            throw new ValidationException("Document of this type is already approved");
        }

        KYCDocument document = KYCDocument.builder()
                .user(user)
                .documentType(request.getDocumentType())
                .documentNumber(request.getDocumentNumber())
                .documentUrl(request.getDocumentUrl())
                .issueDate(request.getIssueDate())
                .expiryDate(request.getExpiryDate())
                .verificationStatus(KYCStatus.PENDING)
                .build();

        KYCDocument savedDocument = kycDocumentRepository.save(document);
        return mapToResponse(savedDocument);
    }

    public KYCDocumentResponse updateKYCDocument(String documentId, KYCDocumentRequest request) {
        KYCDocument document = kycDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found"));

        // Verify ownership
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        if (!document.getUser().getUsername().equals(username)) {
            throw new ValidationException("You can only update your own documents");
        }

        // Only allow updates for pending or rejected documents
        if (document.getVerificationStatus() == KYCStatus.APPROVED) {
            throw new ValidationException("Cannot update approved documents");
        }

        document.setDocumentNumber(request.getDocumentNumber());
        document.setDocumentUrl(request.getDocumentUrl());
        document.setIssueDate(request.getIssueDate());
        document.setExpiryDate(request.getExpiryDate());
        document.setVerificationStatus(KYCStatus.PENDING); // Reset to pending

        KYCDocument savedDocument = kycDocumentRepository.save(document);
        return mapToResponse(savedDocument);
    }

    // Admin methods for KYC verification
    public KYCDocumentResponse approveKYCDocument(String documentId, String verifierUsername, String notes) {
        KYCDocument document = kycDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found"));

        Users verifier = usersRepository.findByUsername(verifierUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Verifier not found"));

        document.setVerificationStatus(KYCStatus.APPROVED);
        document.setVerifiedBy(verifier.getId());
        document.setVerificationDate(LocalDateTime.now());
        document.setVerificationNotes(notes);

        KYCDocument savedDocument = kycDocumentRepository.save(document);
        return mapToResponse(savedDocument);
    }

    public KYCDocumentResponse rejectKYCDocument(String documentId, String verifierUsername, String rejectionReason) {
        KYCDocument document = kycDocumentRepository.findById(documentId)
                .orElseThrow(() -> new ResourceNotFoundException("KYC document not found"));

        Users verifier = usersRepository.findByUsername(verifierUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Verifier not found"));

        document.setVerificationStatus(KYCStatus.REJECTED);
        document.setVerifiedBy(verifier.getId());
        document.setVerificationDate(LocalDateTime.now());
        document.setRejectionReason(rejectionReason);

        KYCDocument savedDocument = kycDocumentRepository.save(document);
        return mapToResponse(savedDocument);
    }

    public List<KYCDocumentResponse> getPendingKYCDocuments() {
        List<KYCDocument> documents = kycDocumentRepository.findByVerificationStatus(KYCStatus.PENDING);
        
        return documents.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private KYCDocumentResponse mapToResponse(KYCDocument document) {
        return KYCDocumentResponse.builder()
                .id(document.getId())
                .documentType(document.getDocumentType())
                .documentNumber(document.getDocumentNumber())
                .documentUrl(document.getDocumentUrl())
                .issueDate(document.getIssueDate())
                .expiryDate(document.getExpiryDate())
                .verificationStatus(document.getVerificationStatus())
                .verifiedBy(document.getVerifiedBy())
                .verificationDate(document.getVerificationDate())
                .verificationNotes(document.getVerificationNotes())
                .rejectionReason(document.getRejectionReason())
                .createdAt(document.getCreatedAt())
                .updatedAt(document.getUpdatedAt())
                .build();
    }
}
