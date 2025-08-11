package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.beneficiary.BeneficiaryCreationRequest;
import in.cts.genc.iba.entity.Beneficiary;
import in.cts.genc.iba.exception.BeneficiaryNotFoundException;
import in.cts.genc.iba.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BeneficiaryService {

    private final BeneficiaryRepository beneficiaryRepository;

    public Beneficiary addBeneficiary(BeneficiaryCreationRequest request) {
        Beneficiary beneficiary = Beneficiary.builder()
                .name(request.getName())
                .accountNumber(request.getAccountNumber())
                .bankName(request.getBankName())
                .ifscCode(request.getIfsc())
                .customerId(request.getCustomerId())
                .build();

        return beneficiaryRepository.save(beneficiary);
    }

    public List<Beneficiary> getBeneficiariesForCustomer(String customerId) {
        return beneficiaryRepository.findByCustomerId(customerId);
    }

    public Beneficiary getBeneficiaryById(String id) {
        return beneficiaryRepository.findById(id)
                .orElseThrow(() -> new BeneficiaryNotFoundException("Beneficiary not found for ID: " + id));
    }

    public void deleteBeneficiary(String id) {
        if (!beneficiaryRepository.existsById(id)) {
            throw new BeneficiaryNotFoundException("Cannot delete. Beneficiary not found for ID: " + id);
        }
        beneficiaryRepository.deleteById(id);
    }
}
