package africa.nkwadoma.nkwadoma.domain.model.financier;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@Builder
public class FinancierInviteResponse {
    private List<Financier> financiers;
    private String inviteMessage;
}
