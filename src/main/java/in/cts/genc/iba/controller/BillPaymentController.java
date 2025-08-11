package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.bill.BillPaymentRequest;
import in.cts.genc.iba.dto.bill.BillPaymentResponse;
import in.cts.genc.iba.dto.bill.RechargeRequest;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.service.BillPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bill/payments")
@RequiredArgsConstructor
public class BillPaymentController {

    private final BillPaymentService billPaymentService;

    @PostMapping("/pay")
    public ResponseEntity<BillPaymentResponse> payBill(@Valid @RequestBody BillPaymentRequest request) {
        BillPaymentResponse response = billPaymentService.payBill(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/recharge")
    public ResponseEntity<BillPaymentResponse> recharge(@Valid @RequestBody RechargeRequest request) {
        BillPaymentResponse response = billPaymentService.recharge(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/history")
    public ResponseEntity<List<BillPaymentResponse>> getPaymentHistory() {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        List<BillPaymentResponse> history = billPaymentService.getPaymentHistory(user);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/history/paged")
    public ResponseEntity<Page<BillPaymentResponse>> getPaymentHistoryPaged(Pageable pageable) {
        Users user = (Users) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        Page<BillPaymentResponse> history = billPaymentService.getPaymentHistory(user, pageable);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<BillPaymentResponse> getPaymentById(@PathVariable String paymentId) {
        BillPaymentResponse payment = billPaymentService.getPaymentById(paymentId);
        return ResponseEntity.ok(payment);
    }

    @GetMapping("/history/range")
    public ResponseEntity<List<BillPaymentResponse>> getPaymentsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<BillPaymentResponse> payments = billPaymentService.getPaymentsByDateRange(startDate, endDate);
        return ResponseEntity.ok(payments);
    }

    @GetMapping("/total")
    public ResponseEntity<Double> getTotalAmountByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        Double total = billPaymentService.getTotalAmountByDateRange(startDate, endDate);
        return ResponseEntity.ok(total);
    }
}
