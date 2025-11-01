package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CreateMandateResponse {

    private boolean success;
    private String message;
    private CreateMandate data;
}
