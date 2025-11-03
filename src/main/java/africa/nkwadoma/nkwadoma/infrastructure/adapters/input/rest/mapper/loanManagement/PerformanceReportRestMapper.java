package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.loanManagement;

import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.loanManagement.PerformanceReportRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.loanManagement.LoanMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", uses = {LoanMapper.class},nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface PerformanceReportRestMapper {
    @Mapping(target = "loan.id", source = "performanceReportRequest.loanId")
    @Mapping(target = "userIdentity.id", source = "userId")
    LoaneePerformanceReport map(String userId, PerformanceReportRequest performanceReportRequest);
}
