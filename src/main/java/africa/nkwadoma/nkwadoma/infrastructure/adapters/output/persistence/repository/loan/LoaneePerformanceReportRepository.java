package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.loan;

import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.loanentity.LoaneePerformanceReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoaneePerformanceReportRepository extends JpaRepository<LoaneePerformanceReportEntity, String> {
}
