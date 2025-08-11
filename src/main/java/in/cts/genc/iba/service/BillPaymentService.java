package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.bill.BillPaymentRequest;
import in.cts.genc.iba.dto.bill.BillPaymentResponse;
import in.cts.genc.iba.dto.bill.RechargeRequest;
import in.cts.genc.iba.entity.BillPayment;
import in.cts.genc.iba.entity.ServiceProvider;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.enums.PaymentStatus;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.exception.ValidationException;
import in.cts.genc.iba.repository.BillPaymentRepository;
import in.cts.genc.iba.repository.ServiceProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class BillPaymentService {

    private final BillPaymentRepository billPaymentRepository;
    private final ServiceProviderRepository serviceProviderRepository;
    private final NotificationService notificationService;

    public BillPaymentResponse payBill(BillPaymentRequest request) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        ServiceProvider serviceProvider = serviceProviderRepository.findById(request.getServiceProviderId())
                .orElseThrow(() -> new ResourceNotFoundException("Service provider not found"));

        // Validate amount limits
        if (serviceProvider.getMinAmount() != null && request.getBillAmount() < serviceProvider.getMinAmount()) {
            throw new ValidationException("Amount is below minimum limit of " + serviceProvider.getMinAmount());
        }
        if (serviceProvider.getMaxAmount() != null && request.getBillAmount() > serviceProvider.getMaxAmount()) {
            throw new ValidationException("Amount exceeds maximum limit of " + serviceProvider.getMaxAmount());
        }

        // Calculate convenience fee
        Double convenienceFee = serviceProvider.getProcessingFee() != null ? serviceProvider.getProcessingFee() : 0.0;
        Double totalAmount = request.getBillAmount() + convenienceFee;

        // Create bill payment record
        BillPayment billPayment = BillPayment.builder()
                .user(user)
                .serviceProvider(serviceProvider)
                .consumerNumber(request.getConsumerNumber())
                .billAmount(request.getBillAmount())
                .convenienceFee(convenienceFee)
                .totalAmount(totalAmount)
                .status(PaymentStatus.PROCESSING)
                .transactionReference(generateTransactionReference())
                .accountDebited(request.getAccountToDebit())
                .remarks(request.getRemarks())
                .paymentDate(LocalDateTime.now())
                .build();

        // Simulate payment processing
        boolean paymentSuccess = processPayment(billPayment);
        
        if (paymentSuccess) {
            billPayment.setStatus(PaymentStatus.SUCCESS);
            billPayment.setProviderReference(generateProviderReference());
            
            // Send notification
            notificationService.sendTransactionNotification(user, 
                "Bill Payment Successful", 
                "Your " + serviceProvider.getName() + " bill payment of ₹" + totalAmount + " was successful.");
        } else {
            billPayment.setStatus(PaymentStatus.FAILED);
            
            // Send failure notification
            notificationService.sendTransactionNotification(user, 
                "Bill Payment Failed", 
                "Your " + serviceProvider.getName() + " bill payment of ₹" + totalAmount + " failed.");
        }

        BillPayment savedPayment = billPaymentRepository.save(billPayment);
        return mapToResponse(savedPayment);
    }

    public BillPaymentResponse recharge(RechargeRequest request) {
        // Convert recharge request to bill payment request
        BillPaymentRequest billRequest = BillPaymentRequest.builder()
                .serviceProviderId(request.getServiceProviderId())
                .consumerNumber(request.getMobileNumber())
                .billAmount(request.getAmount())
                .accountToDebit(request.getAccountToDebit())
                .remarks("Mobile Recharge - " + request.getMobileNumber())
                .build();

        return payBill(billRequest);
    }

    public List<BillPaymentResponse> getPaymentHistory(Users user) {
        return billPaymentRepository.findByUserOrderByCreatedAtDesc(user)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Page<BillPaymentResponse> getPaymentHistory(Users user, Pageable pageable) {
        return billPaymentRepository.findByUserOrderByCreatedAtDesc(user, pageable)
                .map(this::mapToResponse);
    }

    public BillPaymentResponse getPaymentById(String paymentId) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        BillPayment payment = billPaymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found"));

        // Ensure user can only access their own payments
        if (!payment.getUser().getId().equals(user.getId())) {
            throw new ValidationException("Access denied");
        }

        return mapToResponse(payment);
    }

    public List<BillPaymentResponse> getPaymentsByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        return billPaymentRepository.findByUserAndDateRange(user, startDate, endDate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public Double getTotalAmountByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        
        Double total = billPaymentRepository.getTotalAmountByUserAndDateRange(user, startDate, endDate);
        return total != null ? total : 0.0;
    }

    private boolean processPayment(BillPayment billPayment) {
        // Simulate payment processing with 90% success rate
        return Math.random() > 0.1;
    }

    private String generateTransactionReference() {
        return "TXN" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateProviderReference() {
        return "PRV" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
    }

    private BillPaymentResponse mapToResponse(BillPayment payment) {
        return BillPaymentResponse.builder()
                .id(payment.getId())
                .serviceProviderName(payment.getServiceProvider().getName())
                .serviceProviderCode(payment.getServiceProvider().getProviderCode())
                .consumerNumber(payment.getConsumerNumber())
                .billAmount(payment.getBillAmount())
                .convenienceFee(payment.getConvenienceFee())
                .totalAmount(payment.getTotalAmount())
                .status(payment.getStatus())
                .transactionReference(payment.getTransactionReference())
                .providerReference(payment.getProviderReference())
                .billDueDate(payment.getBillDueDate())
                .paymentDate(payment.getPaymentDate())
                .accountDebited(payment.getAccountDebited())
                .remarks(payment.getRemarks())
                .createdAt(payment.getCreatedAt())
                .build();
    }
}
