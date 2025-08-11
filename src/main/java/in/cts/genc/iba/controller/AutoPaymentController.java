package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.bill.AutoPaymentRequest;
import in.cts.genc.iba.dto.bill.AutoPaymentResponse;
import in.cts.genc.iba.service.AutoPaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bill/auto-payments")
@RequiredArgsConstructor
public class AutoPaymentController {

    private final AutoPaymentService autoPaymentService;

    @PostMapping
    public ResponseEntity<AutoPaymentResponse> setupAutoPayment(@Valid @RequestBody AutoPaymentRequest request) {
        AutoPaymentResponse response = autoPaymentService.setupAutoPayment(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<AutoPaymentResponse>> getAllAutoPayments() {
        List<AutoPaymentResponse> autoPayments = autoPaymentService.getUserAutoPayments();
        return ResponseEntity.ok(autoPayments);
    }

    @GetMapping("/active")
    public ResponseEntity<List<AutoPaymentResponse>> getActiveAutoPayments() {
        List<AutoPaymentResponse> activeAutoPayments = autoPaymentService.getActiveAutoPayments();
        return ResponseEntity.ok(activeAutoPayments);
    }

    @PutMapping("/{autoPaymentId}")
    public ResponseEntity<AutoPaymentResponse> updateAutoPayment(
            @PathVariable String autoPaymentId,
            @Valid @RequestBody AutoPaymentRequest request) {
        AutoPaymentResponse response = autoPaymentService.updateAutoPayment(autoPaymentId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{autoPaymentId}")
    public ResponseEntity<String> cancelAutoPayment(@PathVariable String autoPaymentId) {
        autoPaymentService.cancelAutoPayment(autoPaymentId);
        return ResponseEntity.ok("Auto payment cancelled successfully");
    }
}
