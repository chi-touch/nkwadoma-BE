package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder
public class WalletSubAccount {

    private String walletID;
    private boolean createVirtualAccount;
    private RecitalCustomer customer;

}
