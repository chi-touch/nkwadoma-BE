package africa.nkwadoma.nkwadoma.domain.model.wallet;

import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@Setter
@Getter
public class Wallet {

    private String walletId;
    private String identity;
    private String accountId;
    private String accountNumber;
    private String accountWalletId;
    private LocalDateTime createdAt;
    private String customerId;
    private String bankName;
    private WalletCreatedFor createdFor;
    private String alias;
    private String providerID;
    private List<String> operations;
    private List<String> currencies;
    private String connectID;

}
