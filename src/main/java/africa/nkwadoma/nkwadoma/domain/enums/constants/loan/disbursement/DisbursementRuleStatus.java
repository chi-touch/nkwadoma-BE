package africa.nkwadoma.nkwadoma.domain.enums.constants.loan.disbursement;

import lombok.Getter;

@Getter
public enum DisbursementRuleStatus {
    ACTIVE("Active"),
    INACTIVE("Inactive"),
    INVITED("Invited"),
    DEACTIVATED("Deactivate"),
    PENDING_APPROVAL("Pending approval"),
    PENDING_INVITE("Pending invite"),
    APPROVED("Approved"),
    DECLINED("Declined");

    private final String statusName;

    DisbursementRuleStatus(String statusName) {
        this.statusName = statusName;
    }
}
