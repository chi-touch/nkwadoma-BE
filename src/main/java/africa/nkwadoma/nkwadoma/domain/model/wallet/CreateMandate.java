package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class CreateMandate {

    private String email;
    private String connectId;
    private String accountWalletId;
    private String redirectUrl;
}
