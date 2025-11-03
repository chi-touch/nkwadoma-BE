package africa.nkwadoma.nkwadoma.domain.enums.constants.loan.disbursement;

import lombok.Getter;

@Getter
public enum DisbursementRuleStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    DEACTIVATED("Deactivate"),
    PENDING_APPROVAL("Pending approval"),
    APPROVED("Approved"),
    EXECUTED("Executed"),
    DECLINED("Declined");

    private final String statusName;

    DisbursementRuleStatus(String statusName) {
        this.statusName = statusName;
    }
}
