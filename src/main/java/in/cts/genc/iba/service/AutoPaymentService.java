package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.bill.AutoPaymentRequest;
import in.cts.genc.iba.dto.bill.AutoPaymentResponse;
import in.cts.genc.iba.entity.AutoPayment;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.exception.ValidationException;
import in.cts.genc.iba.repository.AutoPaymentRepository;
import in.cts.genc.iba.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AutoPaymentService {

    private final AutoPaymentRepository autoPaymentRepository;
    private final ServiceProviderRepository serviceProviderRepository;
    private final NotificationService notificationService;

    public AutoPaymentResponse setupAutoPayment(AutoPaymentRequest request) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ServiceProvider serviceProvider = serviceProviderRepository.findById(request.getServiceProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));

        // Check if auto payment already exists for this user, provider, and consumer number
        List<AutoPayment> existingAutoPayments = autoPaymentRepository
                .findActiveAutoPaymentByUserAndProviderAndConsumer(user, serviceProvider, request.getConsumerNumber());

        if (!existingAutoPayments.isEmpty()) {
            throw new ValidationException("Auto payment already exists for this consumer number");
        }

        // Calculate next payment date
        LocalDate nextPaymentDate = calculateNextPaymentDate(request.getStartDate(), request.getFrequency());

        AutoPayment autoPayment = AutoPayment.builder()
                .user(user)
                .serviceProvider(serviceProvider)
                .consumerNumber(request.getConsumerNumber())
                .maxAmount(request.getMaxAmount())
                .frequency(request.getFrequency())
                .startDate(request.getStartDate())
                .endDate(request.getEndDate())
                .nextPaymentDate(nextPaymentDate)
                .accountToDebit(request.getAccountToDebit())
                .isActive(true)
                .build();

        AutoPayment savedAutoPayment = autoPaymentRepository.save(autoPayment);

        // Send notification
        notificationService.sendTransactionNotification(user,
                "Auto Payment Setup",
                "Auto payment has been successfully set up for " + serviceProvider.getName());

        return mapToResponse(savedAutoPayment);
    }

    public List<AutoPaymentResponse> getUserAutoPayments() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        return autoPaymentRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<AutoPaymentResponse> getActiveAutoPayments() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        return autoPaymentRepository.findByUserAndIsActiveTrue(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public AutoPaymentResponse updateAutoPayment(String autoPaymentId, AutoPaymentRequest request) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        AutoPayment autoPayment = autoPaymentRepository.findById(autoPaymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Auto payment not found"));

        // Ensure user can only update their own auto payments
        if (!autoPayment.getUser().getId().equals(user.getId())) {
            throw new ValidationException("Access denied");
        }

        ServiceProvider serviceProvider = serviceProviderRepository.findById(request.getServiceProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));

        // Update fields
        autoPayment.setServiceProvider(serviceProvider);
        autoPayment.setConsumerNumber(request.getConsumerNumber());
        autoPayment.setMaxAmount(request.getMaxAmount());
        autoPayment.setFrequency(request.getFrequency());
        autoPayment.setEndDate(request.getEndDate());
        autoPayment.setAccountToDebit(request.getAccountToDebit());

        // Recalculate next payment date if frequency changed
        autoPayment.setNextPaymentDate(calculateNextPaymentDate(LocalDate.now(), request.getFrequency()));

        AutoPayment updatedAutoPayment = autoPaymentRepository.save(autoPayment);

        // Send notification
        notificationService.sendTransactionNotification(user,
                "Auto Payment Updated",
                "Auto payment has been updated for " + serviceProvider.getName());

        return mapToResponse(updatedAutoPayment);
    }

    public void cancelAutoPayment(String autoPaymentId) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        AutoPayment autoPayment = autoPaymentRepository.findById(autoPaymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Auto payment not found"));

        // Ensure user can only cancel their own auto payments
        if (!autoPayment.getUser().getId().equals(user.getId())) {
            throw new ValidationException("Access denied");
        }

        autoPayment.setIsActive(false);
        autoPaymentRepository.save(autoPayment);

        // Send notification
        notificationService.sendTransactionNotification(user,
                "Auto Payment Cancelled",
                "Auto payment has been cancelled for " + autoPayment.getServiceProvider().getName());
    }

    public List<AutoPayment> getDueAutoPayments() {
        return autoPaymentRepository.findDueAutoPayments(LocalDate.now());
    }

    private LocalDate calculateNextPaymentDate(LocalDate startDate, in.cts.genc.iba.enums.AutoPaymentFrequency frequency) {
        LocalDate now = LocalDate.now();
        LocalDate baseDate = startDate.isAfter(now) ? startDate : now;

        return switch (frequency) {
            case WEEKLY -> baseDate.plusWeeks(1);
            case BI_WEEKLY -> baseDate.plusWeeks(2);
            case MONTHLY -> baseDate.plusMonths(1);
            case QUARTERLY -> baseDate.plusMonths(3);
            case HALF_YEARLY -> baseDate.plusMonths(6);
            case YEARLY -> baseDate.plusYears(1);
        };
    }

    private AutoPaymentResponse mapToResponse(AutoPayment autoPayment) {
        return AutoPaymentResponse.builder()
                .id(autoPayment.getId())
                .serviceProviderName(autoPayment.getServiceProvider().getName())
                .serviceProviderCode(autoPayment.getServiceProvider().getProviderCode())
                .consumerNumber(autoPayment.getConsumerNumber())
                .maxAmount(autoPayment.getMaxAmount())
                .frequency(autoPayment.getFrequency())
                .startDate(autoPayment.getStartDate())
                .endDate(autoPayment.getEndDate())
                .nextPaymentDate(autoPayment.getNextPaymentDate())
                .accountToDebit(autoPayment.getAccountToDebit())
                .isActive(autoPayment.getIsActive())
                .createdAt(autoPayment.getCreatedAt())
                .updatedAt(autoPayment.getUpdatedAt())
                .build();
    }
}
