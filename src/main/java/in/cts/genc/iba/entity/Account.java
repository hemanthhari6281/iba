package in.cts.genc.iba.entity;

import in.cts.genc.iba.enums.AccountType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {
    @Id
    @Column(length = 36)
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private Users user;

    @Column(nullable = false, unique = true)
    private String accountNumber;

    @Column(nullable = false)
    private String ifsc;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    @Column(nullable = false)
    private double balance;

    @Column(nullable = false)
    private LocalDateTime createdAt;
}
