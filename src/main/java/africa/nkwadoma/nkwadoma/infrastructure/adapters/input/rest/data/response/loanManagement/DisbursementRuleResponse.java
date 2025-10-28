package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.loanManagement;

import africa.nkwadoma.nkwadoma.domain.enums.DisbursementInterval;
import africa.nkwadoma.nkwadoma.domain.enums.constants.loan.disbursement.DisbursementRuleStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class DisbursementRuleResponse {
    private String id;
    private String name;
    private DisbursementInterval interval;
    private int numberOfUsage;
    private List<Double> percentageDistribution;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
//    private LocalDateTime dateCreated;
//    private String createdBy;
    private DisbursementRuleStatus disbursementRuleStatus;
}
