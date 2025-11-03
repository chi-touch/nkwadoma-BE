package africa.nkwadoma.nkwadoma.domain.service.loanmanagement;

import africa.nkwadoma.nkwadoma.application.ports.input.loanmanagement.PerformanceReportUseCase;
import africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement.LoanOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement.LoaneePerformanceReportOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.constants.loan.LoanMessages;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.Loan;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Slf4j
@EnableAsync
@Service
public class PerformanceReportService implements PerformanceReportUseCase {

    private final LoanOutputPort loanOutputPort;
    private final LoaneePerformanceReportOutputPort loaneePerformanceReportOutputPort;


    @Override
    public String addPerformanceReport(LoaneePerformanceReport loaneePerformanceReport) throws MeedlException {
        MeedlValidator.validateObjectInstance(loaneePerformanceReport, "Loanee's performance report is required");
        MeedlValidator.validateObjectInstance(loaneePerformanceReport.getLoan(), "Loan to attach performance report can not be empty");
        MeedlValidator.validateUUID(loaneePerformanceReport.getLoan().getId(), LoanMessages.LOAN_ID_REQUIRED.getMessage());
        MeedlValidator.validateDataElement(loaneePerformanceReport.getPerformance(), "Performance report is required");

        Loan foundLoan = loanOutputPort.findLoanById(loaneePerformanceReport.getLoan().getId());
        loaneePerformanceReport.setDateAdded(LocalDateTime.now());
        loaneePerformanceReport.setLoan(foundLoan);
        loaneePerformanceReportOutputPort.save(loaneePerformanceReport);
        return "Performance report added successfully";
    }
}
