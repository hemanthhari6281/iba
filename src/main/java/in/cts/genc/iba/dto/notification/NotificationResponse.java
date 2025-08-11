package in.cts.genc.iba.dto.notification;

import in.cts.genc.iba.enums.NotificationType;
import in.cts.genc.iba.enums.NotificationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponse {
    
    private String id;
    private NotificationType notificationType;
    private String title;
    private String message;
    private NotificationStatus status;
    private String referenceId;
    private LocalDateTime readAt;
    private LocalDateTime createdAt;
}
