package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.loanentity;

import africa.nkwadoma.nkwadoma.domain.model.loan.Loan;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class LoaneePerformanceReportEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String performance;
    private LocalDateTime dateAdded;
    @OneToOne
    private LoanEntity loanEntity;
}
