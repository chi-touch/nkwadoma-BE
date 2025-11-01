package africa.nkwadoma.nkwadoma.domain.model.wallet;

import africa.nkwadoma.nkwadoma.domain.model.bankdetail.BankDetail;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
public class WalletBankDetail {

    private String id;
    private Wallet wallet;
    private BankDetail bankDetail;
    private LocalDateTime dateLinked;
    private String redirectUrl;
}
