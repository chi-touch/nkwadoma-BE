package africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;

public interface LoaneePerformanceReportOutputPort {
    LoaneePerformanceReport save(LoaneePerformanceReport loaneePerformanceReport) throws MeedlException;
}
