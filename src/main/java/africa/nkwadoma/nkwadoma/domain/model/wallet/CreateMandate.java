package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@Builder
@ToString
public class CreateMandate {

    private String email;
    private String callbackUrl;
    private String connectId;
    private String accountWalletId;
    private String redirectUrl;
}
