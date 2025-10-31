package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.loanmanagement;

import africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement.LoaneePerformanceReportOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.loanManagement.LoaneePerformanceReportMapper;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.loanentity.LoaneePerformanceReportEntity;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.loan.LoaneePerformanceReportRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@RequiredArgsConstructor
@Component
public class LoaneePerformanceReportAdapter implements LoaneePerformanceReportOutputPort {
    private final LoaneePerformanceReportMapper loaneePerformanceReportMapper;
    private final LoaneePerformanceReportRepository loaneePerformanceReportRepository;

    @Override
    public LoaneePerformanceReport save(LoaneePerformanceReport loaneePerformanceReport) throws MeedlException {
        MeedlValidator.validateObjectInstance(loaneePerformanceReport, "Performance report is required");
        MeedlValidator.validateDataElement(loaneePerformanceReport.getPerformance(), "Performance report is required");

        LoaneePerformanceReportEntity loaneePerformanceReportEntity = loaneePerformanceReportMapper.map(loaneePerformanceReport);
        loaneePerformanceReportEntity = loaneePerformanceReportRepository.save(loaneePerformanceReportEntity);
        return loaneePerformanceReportMapper.map(loaneePerformanceReportEntity);
    }
}
