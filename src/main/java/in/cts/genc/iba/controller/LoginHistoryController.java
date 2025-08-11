package in.cts.genc.iba.controller;

import in.cts.genc.iba.entity.LoginHistory;
import in.cts.genc.iba.service.LoginHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/login-history")
@RequiredArgsConstructor
public class LoginHistoryController {

    private final LoginHistoryService loginHistoryService;

    @GetMapping
    public ResponseEntity<List<LoginHistory>> getLoginHistory() {
        List<LoginHistory> history = loginHistoryService.getUserLoginHistory();
        return ResponseEntity.ok(history);
    }

    @GetMapping("/range")
    public ResponseEntity<List<LoginHistory>> getLoginHistoryByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        List<LoginHistory> history = loginHistoryService.getUserLoginHistoryByDateRange(startDate, endDate);
        return ResponseEntity.ok(history);
    }

    @GetMapping("/ip/{ipAddress}")
    public ResponseEntity<List<LoginHistory>> getLoginsByIpAddress(@PathVariable String ipAddress) {
        List<LoginHistory> history = loginHistoryService.getLoginsByIpAddress(ipAddress);
        return ResponseEntity.ok(history);
    }
}
