package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Setter
@Getter
public class LinkBankDetailResponse {

    private String id;
    private String walletId;
    private String bankName;
    private String accountNumber;
    private String bankDetailId;
    private LocalDateTime dateLinked;
    private String redirectUrl;
}
