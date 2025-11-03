package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.controllers.loanmanagement;

import africa.nkwadoma.nkwadoma.application.ports.input.loanmanagement.PerformanceReportUseCase;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.loanManagement.PerformanceReportRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.appResponse.ApiResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.loanManagement.PerformanceReportRestMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.message.UrlConstant.PERFORMANCE_REPORT;

@RequestMapping(PERFORMANCE_REPORT)
@RequiredArgsConstructor
@RestController
@Slf4j
public class PerformanceReportController {
    private final PerformanceReportUseCase performanceReportUseCase;
    private final PerformanceReportRestMapper performanceReportRestMapper;

    @PreAuthorize(
//            "hasRole('MEEDL_SUPER_ADMIN') " +
            "or hasRole('PORTFOLIO_MANAGER')" +
            "or hasRole('ORGANIZATION_SUPER_ADMIN')" +
            "or hasRole('ORGANIZATION_ADMIN')" +
            "or hasRole('ORGANIZATION_ASSOCIATE')")
    @PostMapping("/loanee/add")
    public ResponseEntity<ApiResponse<?>> addPerformanceReport(@AuthenticationPrincipal Jwt meedlUser,
                                                               @Valid @RequestBody PerformanceReportRequest performanceReportRequest)
            throws MeedlException {
        log.info("Add performance report: {}",performanceReportRequest);
        LoaneePerformanceReport loaneePerformanceReport = performanceReportRestMapper.map(meedlUser.getClaimAsString("sub"), performanceReportRequest);
        String message = performanceReportUseCase.addPerformanceReport(loaneePerformanceReport);

        log.info("Add performance report response: {}", message);
        ApiResponse<String> apiResponse = ApiResponse.<String>builder()
                .message(message)
                .statusCode(HttpStatus.OK.toString()).build();
        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

}
