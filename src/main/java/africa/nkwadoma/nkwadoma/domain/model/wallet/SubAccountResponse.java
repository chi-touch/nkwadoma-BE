package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder
public class SubAccountResponse {

    private String walletId;
    private String customerId;
    private String accountWalletId;
    private String customerEmail;
    private String customerName;
    private String bankName;
    private String accountNumber;
    private String currency;
}
