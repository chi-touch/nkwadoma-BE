package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet;

import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Builder
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class WalletEntity {

    @Id
    private String walletId;
    private String identity;
    private String accountId;
    private String accountNumber;
    private LocalDateTime createdAt;
    private String customerId;
    private String bankName;
    @Enumerated(EnumType.STRING)
    private WalletCreatedFor createdFor;
    private String providerId;
    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "text[]")
    private List<String> operations;
    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "text[]")
    private List<String> currencies;
    private String connectId;
    private BigDecimal balance;

}
