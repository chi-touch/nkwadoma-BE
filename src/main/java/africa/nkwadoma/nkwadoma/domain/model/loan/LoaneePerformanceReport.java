package africa.nkwadoma.nkwadoma.domain.model.loan;

import africa.nkwadoma.nkwadoma.domain.model.identity.UserIdentity;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
@Builder
public class LoaneePerformanceReport {
    private String id;
    private String actorId;
    private UserIdentity userIdentity;
    private String performance;
    private LocalDateTime dateAdded;
    private Loan loan;
}
