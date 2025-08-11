package in.cts.genc.iba.controller;

import in.cts.genc.iba.dto.security.AlertSettingsRequest;
import in.cts.genc.iba.dto.security.SecurityQuestionRequest;
import in.cts.genc.iba.entity.AlertSettings;
import in.cts.genc.iba.entity.SecurityQuestion;
import in.cts.genc.iba.service.AlertSettingsService;
import in.cts.genc.iba.service.SecurityQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/security")
@RequiredArgsConstructor
public class SecurityController {

    private final SecurityQuestionService securityQuestionService;
    private final AlertSettingsService alertSettingsService;

    // Security Questions endpoints
    @GetMapping("/questions")
    public ResponseEntity<List<SecurityQuestion>> getSecurityQuestions() {
        List<SecurityQuestion> questions = securityQuestionService.getUserSecurityQuestions();
        return ResponseEntity.ok(questions);
    }

    @PostMapping("/questions")
    public ResponseEntity<SecurityQuestion> addSecurityQuestion(@Valid @RequestBody SecurityQuestionRequest request) {
        SecurityQuestion question = securityQuestionService.addSecurityQuestion(request);
        return ResponseEntity.ok(question);
    }

    @PutMapping("/questions/{id}")
    public ResponseEntity<SecurityQuestion> updateSecurityQuestion(
            @PathVariable String id, 
            @Valid @RequestBody SecurityQuestionRequest request) {
        SecurityQuestion question = securityQuestionService.updateSecurityQuestion(id, request);
        return ResponseEntity.ok(question);
    }

    @DeleteMapping("/questions/{id}")
    public ResponseEntity<String> deleteSecurityQuestion(@PathVariable String id) {
        securityQuestionService.deleteSecurityQuestion(id);
        return ResponseEntity.ok("Security question deleted successfully");
    }

    // Alert Settings endpoints
    @GetMapping("/alert-settings")
    public ResponseEntity<AlertSettings> getAlertSettings() {
        AlertSettings settings = alertSettingsService.getUserAlertSettings();
        return ResponseEntity.ok(settings);
    }

    @PutMapping("/alert-settings")
    public ResponseEntity<AlertSettings> updateAlertSettings(@Valid @RequestBody AlertSettingsRequest request) {
        AlertSettings settings = alertSettingsService.updateAlertSettings(request);
        return ResponseEntity.ok(settings);
    }
}
