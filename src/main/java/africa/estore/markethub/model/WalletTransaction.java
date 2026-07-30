package africa.estore.markethub.model;

import africa.estore.markethub.Enum.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class WalletTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @ManyToOne(fetch = FetchType.LAZY)
    private Wallet wallet;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private Long amountKobo;
    private String reference;
    @CreationTimestamp
    private LocalDateTime timestamp;
}
