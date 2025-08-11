package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.bill.BillDueAlertRequest;
import in.cts.genc.iba.entity.BillDueAlert;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.repository.BillDueAlertRepository;
import in.cts.genc.iba.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BillDueAlertService {

    private final BillDueAlertRepository billDueAlertRepository;
    private final ServiceProviderRepository serviceProviderRepository;
    private final NotificationService notificationService;

    public BillDueAlert createDueAlert(BillDueAlertRequest request) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ServiceProvider serviceProvider = serviceProviderRepository.findById(request.getServiceProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));

        BillDueAlert alert = BillDueAlert.builder()
                .user(user)
                .serviceProvider(serviceProvider)
                .consumerNumber(request.getConsumerNumber())
                .dueDate(request.getDueDate())
                .billAmount(request.getBillAmount())
                .title(request.getTitle())
                .message(request.getMessage())
                .daysBeforeDue(request.getDaysBeforeDue())
                .isSent(false)
                .build();

        return billDueAlertRepository.save(alert);
    }

    public List<BillDueAlert> getUserAlerts() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return billDueAlertRepository.findByUserOrderByDueDateAsc(user);
    }

    public List<BillDueAlert> getUpcomingAlerts() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        return billDueAlertRepository.findUpcomingAlertsByUser(user, LocalDate.now());
    }

    public void processDueAlerts() {
        LocalDate today = LocalDate.now();
        LocalDate endDate = today.plusDays(7); // Check alerts for next 7 days

        List<BillDueAlert> unsentAlerts = billDueAlertRepository.findUnsentAlertsByDateRange(today, endDate);

        for (BillDueAlert alert : unsentAlerts) {
            LocalDate alertDate = alert.getDueDate().minusDays(alert.getDaysBeforeDue());
            
            if (!alertDate.isAfter(today)) {
                // Send alert notification
                notificationService.sendTransactionNotification(
                    alert.getUser(),
                    alert.getTitle(),
                    alert.getMessage()
                );

                // Mark as sent
                alert.setIsSent(true);
                alert.setSentAt(java.time.LocalDateTime.now());
                billDueAlertRepository.save(alert);
            }
        }
    }

    public void deleteAlert(String alertId) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        BillDueAlert alert = billDueAlertRepository.findById(alertId)
                .orElseThrow(() -> new ResourceNotFoundException("Alert not found"));

        if (!alert.getUser().getId().equals(user.getId())) {
            throw new in.cts.genc.iba.exception.ValidationException("Access denied");
        }

        billDueAlertRepository.delete(alert);
    }
}
