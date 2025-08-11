package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.kyc.KYCDocumentRequest;
import in.cts.genc.iba.dto.kyc.KYCDocumentResponse;
import in.cts.genc.iba.service.KYCService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/kyc")
@RequiredArgsConstructor
public class KYCController {

    private final KYCService kycService;

    @GetMapping("/documents")
    public ResponseEntity<List<KYCDocumentResponse>> getKYCDocuments() {
        List<KYCDocumentResponse> documents = kycService.getUserKYCDocuments();
        return ResponseEntity.ok(documents);
    }

    @PostMapping("/documents")
    public ResponseEntity<KYCDocumentResponse> submitKYCDocument(@Valid @RequestBody KYCDocumentRequest request) {
        KYCDocumentResponse document = kycService.submitKYCDocument(request);
        return ResponseEntity.ok(document);
    }

    @PutMapping("/documents/{id}")
    public ResponseEntity<KYCDocumentResponse> updateKYCDocument(
            @PathVariable String id, 
            @Valid @RequestBody KYCDocumentRequest request) {
        KYCDocumentResponse document = kycService.updateKYCDocument(id, request);
        return ResponseEntity.ok(document);
    }

    // Admin endpoints for KYC verification
    @PostMapping("/documents/{id}/approve")
    public ResponseEntity<KYCDocumentResponse> approveKYCDocument(
            @PathVariable String id,
            @RequestParam String notes) {
        // In a real app, you would get the verifier from JWT token
        String verifierUsername = "admin"; // Placeholder
        KYCDocumentResponse document = kycService.approveKYCDocument(id, verifierUsername, notes);
        return ResponseEntity.ok(document);
    }

    @PostMapping("/documents/{id}/reject")
    public ResponseEntity<KYCDocumentResponse> rejectKYCDocument(
            @PathVariable String id,
            @RequestParam String rejectionReason) {
        // In a real app, you would get the verifier from JWT token
        String verifierUsername = "admin"; // Placeholder
        KYCDocumentResponse document = kycService.rejectKYCDocument(id, verifierUsername, rejectionReason);
        return ResponseEntity.ok(document);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<KYCDocumentResponse>> getPendingKYCDocuments() {
        List<KYCDocumentResponse> documents = kycService.getPendingKYCDocuments();
        return ResponseEntity.ok(documents);
    }
}
