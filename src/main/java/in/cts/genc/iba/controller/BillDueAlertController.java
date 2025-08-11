package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.bill.BillDueAlertRequest;
import in.cts.genc.iba.entity.BillDueAlert;
import in.cts.genc.iba.service.BillDueAlertService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/bill/alerts")
@RequiredArgsConstructor
public class BillDueAlertController {

    private final BillDueAlertService billDueAlertService;

    @PostMapping
    public ResponseEntity<BillDueAlert> createDueAlert(@Valid @RequestBody BillDueAlertRequest request) {
        BillDueAlert alert = billDueAlertService.createDueAlert(request);
        return ResponseEntity.ok(alert);
    }

    @GetMapping
    public ResponseEntity<List<BillDueAlert>> getUserAlerts() {
        List<BillDueAlert> alerts = billDueAlertService.getUserAlerts();
        return ResponseEntity.ok(alerts);
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<BillDueAlert>> getUpcomingAlerts() {
        List<BillDueAlert> alerts = billDueAlertService.getUpcomingAlerts();
        return ResponseEntity.ok(alerts);
    }

    @DeleteMapping("/{alertId}")
    public ResponseEntity<String> deleteAlert(@PathVariable String alertId) {
        billDueAlertService.deleteAlert(alertId);
        return ResponseEntity.ok("Alert deleted successfully");
    }
}
