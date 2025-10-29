package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
@Builder
public class FundWallet {

    private String accountWalletId;
    private BigDecimal amount;
    private String reference;
    private String currency;
    private String description;
    private String redirectUrl;
}
