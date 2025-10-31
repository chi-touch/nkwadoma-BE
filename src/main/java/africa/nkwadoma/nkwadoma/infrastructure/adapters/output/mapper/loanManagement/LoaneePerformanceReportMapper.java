package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.loanManagement;

import africa.nkwadoma.nkwadoma.domain.model.loan.LoaneePerformanceReport;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.loanentity.LoaneePerformanceReportEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", uses = {LoanMapper.class},nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LoaneePerformanceReportMapper {
    @Mapping(target = "loanEntity", source = "loan")
    LoaneePerformanceReportEntity map(LoaneePerformanceReport loaneePerformanceReport);

    LoaneePerformanceReport map(LoaneePerformanceReportEntity loaneePerformanceReportEntity);
}
