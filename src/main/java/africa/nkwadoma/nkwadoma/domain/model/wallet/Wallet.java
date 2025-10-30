package africa.nkwadoma.nkwadoma.domain.model.wallet;

import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Setter
@Getter
@ToString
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
    @JsonProperty("providerID")
    private String providerId;
    private List<String> operations;
    private List<String> currencies;
    @JsonProperty("connectID")
    private String connectId;
    private BigDecimal balance;
    private String link;
    private boolean status;
    private String reference;


}
