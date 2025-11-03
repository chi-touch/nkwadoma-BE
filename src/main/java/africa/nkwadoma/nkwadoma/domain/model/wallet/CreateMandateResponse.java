package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class CreateMandateResponse {

    private boolean success;
    private String message;
    private CreateMandate data;
}
