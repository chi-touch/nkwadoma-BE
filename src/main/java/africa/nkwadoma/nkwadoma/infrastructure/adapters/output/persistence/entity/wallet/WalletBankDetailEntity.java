package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;

@Setter
@Getter
@Entity
public class WalletBankDetailEntity {

    @Id
    @UuidGenerator
    private String id;
    @ManyToOne
    @JoinColumn(name = "wallet_id", nullable = false)
    private WalletEntity wallet;
    @ManyToOne
    @JoinColumn(name = "bank_detail_id", nullable = false)
    private BankDetailEntity bankDetail;
    private LocalDateTime dateLinked;

}
