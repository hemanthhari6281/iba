package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.bill.ServiceProviderResponse;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.enums.BillType;
import in.cts.genc.iba.enums.ServiceProviderStatus;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ServiceProviderService {

    private final ServiceProviderRepository serviceProviderRepository;

    public List<ServiceProviderResponse> getAllActiveProviders() {
        return serviceProviderRepository.findByStatus(ServiceProviderStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ServiceProviderResponse> getProvidersByBillType(BillType billType) {
        return serviceProviderRepository.findByBillTypeAndStatus(billType, ServiceProviderStatus.ACTIVE)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ServiceProviderResponse getProviderById(String id) {
        ServiceProvider provider = serviceProviderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));
        return mapToResponse(provider);
    }

    public ServiceProviderResponse getProviderByCode(String providerCode) {
        ServiceProvider provider = serviceProviderRepository.findByProviderCode(providerCode)
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));
        return mapToResponse(provider);
    }

    public List<ServiceProviderResponse> searchProviders(String name) {
        return serviceProviderRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .filter(provider -> provider.getStatus() == ServiceProviderStatus.ACTIVE)
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private ServiceProviderResponse mapToResponse(ServiceProvider provider) {
        return ServiceProviderResponse.builder()
                .id(provider.getId())
                .name(provider.getName())
                .billType(provider.getBillType())
                .providerCode(provider.getProviderCode())
                .logoUrl(provider.getLogoUrl())
                .minAmount(provider.getMinAmount())
                .maxAmount(provider.getMaxAmount())
                .processingFee(provider.getProcessingFee())
                .status(provider.getStatus())
                .customerCareNumber(provider.getCustomerCareNumber())
                .websiteUrl(provider.getWebsiteUrl())
                .description(provider.getDescription())
                .build();
    }
}
