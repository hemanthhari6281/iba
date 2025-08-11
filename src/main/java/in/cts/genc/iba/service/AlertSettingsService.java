package in.cts.genc.iba.service;

import in.cts.genc.iba.dto.security.AlertSettingsRequest;
import in.cts.genc.iba.entity.AlertSettings;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.repository.AlertSettingsRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class AlertSettingsService {

    private final AlertSettingsRepository alertSettingsRepository;
    private final UsersRepository usersRepository;

    public AlertSettings getUserAlertSettings() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return alertSettingsRepository.findByUser(user)
                .orElse(createDefaultAlertSettings(user));
    }

    public AlertSettings updateAlertSettings(AlertSettingsRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        AlertSettings settings = alertSettingsRepository.findByUser(user)
                .orElse(createDefaultAlertSettings(user));

        // Update only non-null fields
        if (request.getTransactionAlertsEnabled() != null) {
            settings.setTransactionAlertsEnabled(request.getTransactionAlertsEnabled());
        }
        if (request.getTransactionAlertThreshold() != null) {
            settings.setTransactionAlertThreshold(request.getTransactionAlertThreshold());
        }
        if (request.getTransactionAlertType() != null) {
            settings.setTransactionAlertType(request.getTransactionAlertType());
        }
        if (request.getLoginAlertsEnabled() != null) {
            settings.setLoginAlertsEnabled(request.getLoginAlertsEnabled());
        }
        if (request.getLoginAlertType() != null) {
            settings.setLoginAlertType(request.getLoginAlertType());
        }
        if (request.getBalanceAlertsEnabled() != null) {
            settings.setBalanceAlertsEnabled(request.getBalanceAlertsEnabled());
        }
        if (request.getMinimumBalanceThreshold() != null) {
            settings.setMinimumBalanceThreshold(request.getMinimumBalanceThreshold());
        }
        if (request.getSecurityAlertsEnabled() != null) {
            settings.setSecurityAlertsEnabled(request.getSecurityAlertsEnabled());
        }
        if (request.getSecurityAlertType() != null) {
            settings.setSecurityAlertType(request.getSecurityAlertType());
        }
        if (request.getPromotionalAlertsEnabled() != null) {
            settings.setPromotionalAlertsEnabled(request.getPromotionalAlertsEnabled());
        }

        return alertSettingsRepository.save(settings);
    }

    private AlertSettings createDefaultAlertSettings(Users user) {
        return AlertSettings.builder()
                .user(user)
                .build(); // Builder will use @Builder.Default values
    }

    public AlertSettings getAlertSettingsByUserId(String userId) {
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return alertSettingsRepository.findByUser(user)
                .orElse(createDefaultAlertSettings(user));
    }
}
