package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.walletManagement;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Setter
@Getter
public class FundWalletRequest {

    private BigDecimal amount;
    private String description;
}
