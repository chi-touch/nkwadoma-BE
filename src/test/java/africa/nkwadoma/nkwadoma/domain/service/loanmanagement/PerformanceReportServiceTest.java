package africa.nkwadoma.nkwadoma.domain.service.loanmanagement;

import africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement.LoanOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.loanmanagement.LoaneePerformanceReportOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.Loan;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PerformanceReportServiceTest {

    @Mock
    private LoanOutputPort loanOutputPort;

    @Mock
    private LoaneePerformanceReportOutputPort loaneePerformanceReportOutputPort;

    @InjectMocks
    private PerformanceReportService performanceReportService;

    @Test
    void testAddPerformanceReport_Success() throws MeedlException {
        Loan mockLoan = new Loan();
        mockLoan.setId(UUID.randomUUID().toString());

        LoaneePerformanceReport report = new LoaneePerformanceReport();
        report.setPerformance("Excellent");
        report.setLoan(mockLoan);

        when(loanOutputPort.findLoanById(mockLoan.getId())).thenReturn(mockLoan);
        when(loaneePerformanceReportOutputPort.save(any())).thenReturn(report);

        String result = performanceReportService.addPerformanceReport(report);

        assertEquals("Performance report added successfully", result);
        verify(loanOutputPort, times(1)).findLoanById(mockLoan.getId());
        verify(loaneePerformanceReportOutputPort, times(1)).save(any(LoaneePerformanceReport.class));
    }

    @Test
    void testAddPerformanceReport_NullReport_ThrowsException() {
        assertThrows(MeedlException.class, () -> performanceReportService.addPerformanceReport(null));
    }

    @Test
    void testAddPerformanceReport_NullLoan_ThrowsException() {
        LoaneePerformanceReport report = new LoaneePerformanceReport();
        assertThrows(MeedlException.class, () -> performanceReportService.addPerformanceReport(report));
    }
}
