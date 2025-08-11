package in.cts.genc.iba.repository;

import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.enums.BillType;
import in.cts.genc.iba.enums.ServiceProviderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ServiceProviderRepository extends JpaRepository<ServiceProvider, String> {
    
    List<ServiceProvider> findByBillTypeAndStatus(BillType billType, ServiceProviderStatus status);
    
    List<ServiceProvider> findByStatus(ServiceProviderStatus status);
    
    Optional<ServiceProvider> findByProviderCode(String providerCode);
    
    List<ServiceProvider> findByBillType(BillType billType);
    
    List<ServiceProvider> findByNameContainingIgnoreCase(String name);
}
