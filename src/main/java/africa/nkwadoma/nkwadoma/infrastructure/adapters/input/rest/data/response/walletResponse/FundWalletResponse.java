package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class FundWalletResponse {

    private String reference;
    private String link;
    private boolean status;

}
