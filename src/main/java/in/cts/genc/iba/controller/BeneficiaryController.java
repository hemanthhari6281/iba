package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.beneficiary.BeneficiaryCreationRequest;
import in.cts.genc.iba.entity.Beneficiary;
import in.cts.genc.iba.service.BeneficiaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/beneficiaries")
@RequiredArgsConstructor
public class BeneficiaryController {

    private final BeneficiaryService beneficiaryService;

    @PostMapping("/")
    public ResponseEntity<Beneficiary> addBeneficiary(@Valid @RequestBody BeneficiaryCreationRequest request) {
        Beneficiary saved = beneficiaryService.addBeneficiary(request);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<Beneficiary>> getBeneficiariesForCustomer(@PathVariable String customerId) {
        List<Beneficiary> list = beneficiaryService.getBeneficiariesForCustomer(customerId);
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Beneficiary> getBeneficiaryById(@PathVariable String id) {
        Beneficiary beneficiary = beneficiaryService.getBeneficiaryById(id);
        return ResponseEntity.ok(beneficiary);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBeneficiary(@PathVariable String id) {
        beneficiaryService.deleteBeneficiary(id);
        return ResponseEntity.noContent().build();
    }
}
