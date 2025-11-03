package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Builder
public class Provider {

    private String providerId;
    private String providerName;
    private String providerLogo;
    private String providerType;
    private String connectID;
}
