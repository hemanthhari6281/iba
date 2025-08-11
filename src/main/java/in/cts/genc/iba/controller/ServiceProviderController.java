package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.bill.ServiceProviderResponse;
import in.cts.genc.iba.enums.BillType;
import in.cts.genc.iba.service.ServiceProviderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bill/providers")
@RequiredArgsConstructor
public class ServiceProviderController {

    private final ServiceProviderService serviceProviderService;

    @GetMapping
    public ResponseEntity<List<ServiceProviderResponse>> getAllProviders() {
        List<ServiceProviderResponse> providers = serviceProviderService.getAllActiveProviders();
        return ResponseEntity.ok(providers);
    }

    @GetMapping("/type/{billType}")
    public ResponseEntity<List<ServiceProviderResponse>> getProvidersByType(@PathVariable BillType billType) {
        List<ServiceProviderResponse> providers = serviceProviderService.getProvidersByBillType(billType);
        return ResponseEntity.ok(providers);
    }

    @GetMapping("/{providerId}")
    public ResponseEntity<ServiceProviderResponse> getProviderById(@PathVariable String providerId) {
        ServiceProviderResponse provider = serviceProviderService.getProviderById(providerId);
        return ResponseEntity.ok(provider);
    }

    @GetMapping("/code/{providerCode}")
    public ResponseEntity<ServiceProviderResponse> getProviderByCode(@PathVariable String providerCode) {
        ServiceProviderResponse provider = serviceProviderService.getProviderByCode(providerCode);
        return ResponseEntity.ok(provider);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ServiceProviderResponse>> searchProviders(@RequestParam String name) {
        List<ServiceProviderResponse> providers = serviceProviderService.searchProviders(name);
        return ResponseEntity.ok(providers);
    }
}
