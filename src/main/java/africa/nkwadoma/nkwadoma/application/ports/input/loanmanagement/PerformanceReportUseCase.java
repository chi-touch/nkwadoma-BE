package africa.nkwadoma.nkwadoma.application.ports.input.loanmanagement;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.Loan;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;

public interface PerformanceReportUseCase {
    String addPerformanceReport(LoaneePerformanceReport loaneePerformanceReport) throws MeedlException;
}
