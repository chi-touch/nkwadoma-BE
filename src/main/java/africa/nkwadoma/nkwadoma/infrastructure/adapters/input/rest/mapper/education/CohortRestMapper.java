package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.education;

import africa.nkwadoma.nkwadoma.domain.model.education.Cohort;
import africa.nkwadoma.nkwadoma.domain.model.education.LoanBreakdown;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.education.CreateCohortRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.education.EditCohortRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.loanManagement.LoaneeLoanBreakdownRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.education.CohortResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.education.CohortsResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.loanManagement.LoanBreakdownResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface CohortRestMapper {


    Cohort toCohort(CreateCohortRequest createCohortRequest);

    @Mapping(target = "amountReceived", source = "totalAmountReceived")
    @Mapping(target = "amountRequested", source = "totalAmountRequested")
    @Mapping(target = "amountOutstanding", source = "totalOutstandingAmount")
    @Mapping(target = "totalAmountRepaid", source = "totalAmountRepaid")
    CohortResponse toCohortResponse(Cohort cohort);

    LoanBreakdownResponse toLoanBreakdownResponse(LoanBreakdown loanBreakdown);

    @Mapping(target = "loanBreakdowns", source = "loanBreakdown")
    Cohort mapEditCohortRequestToCohort(EditCohortRequest editCohortRequest);

    LoanBreakdown mapLoanBreakDownRequestToLoanBreakDown( LoaneeLoanBreakdownRequest loanBreakdownRequest);

    List<LoanBreakdown> mapLoanBreakDownRequestToLoanBreakDown(List<LoaneeLoanBreakdownRequest> loanBreakdownRequest);

    List<CohortResponse> toCohortResponses(List<Cohort> cohorts);

    List<LoanBreakdownResponse> toLoanBreakdownResponses(List<LoanBreakdown> loanBreakdowns);


    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    @Mapping(target = "numberOfLoanees", source = "numberOfLoanees")
    @Mapping(target = "amountReceived", source = "totalAmountReceived")
    @Mapping(target = "amountRequested", source = "totalAmountRequested")
    @Mapping(target = "amountOutstanding", source = "totalOutstandingAmount")
    CohortsResponse toCohortsResponse(Cohort cohort);
}
