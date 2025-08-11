package in.cts.genc.iba.service;

import in.cts.genc.iba.entity.LoginHistory;
import in.cts.genc.iba.entity.Users;
import in.cts.genc.iba.exception.ResourceNotFoundException;
import in.cts.genc.iba.repository.LoginHistoryRepository;
import in.cts.genc.iba.repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class LoginHistoryService {

    private final LoginHistoryRepository loginHistoryRepository;
    private final UsersRepository usersRepository;

    public List<LoginHistory> getUserLoginHistory() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return loginHistoryRepository.findByUserOrderByLoginTimeDesc(user);
    }

    public List<LoginHistory> getUserLoginHistoryByDateRange(LocalDateTime startDate, LocalDateTime endDate) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return loginHistoryRepository.findByUserAndDateRange(user, startDate, endDate);
    }

    public void recordLogin(String username, String ipAddress, String userAgent, 
                           String deviceInfo, String location, String status, String failureReason) {
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        LoginHistory loginHistory = LoginHistory.builder()
                .user(user)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .deviceInfo(deviceInfo)
                .location(location)
                .loginStatus(status)
                .failureReason(failureReason)
                .build();

        loginHistoryRepository.save(loginHistory);
    }

    public void recordLogout(String sessionId, LocalDateTime logoutTime, Long sessionDuration) {
        // In a real implementation, you would track sessions and update logout time
        // For now, this is a placeholder for the logout recording logic
    }

    public Long getFailedLoginAttempts(String username, LocalDateTime since) {
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return loginHistoryRepository.countFailedLoginAttemptsSince(user, since);
    }

    public List<LoginHistory> getLoginsByIpAddress(String ipAddress) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return loginHistoryRepository.findByUserAndIpAddress(user, ipAddress);
    }
}
