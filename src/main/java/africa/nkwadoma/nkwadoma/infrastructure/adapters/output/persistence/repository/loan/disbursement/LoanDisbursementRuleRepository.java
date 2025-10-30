package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.loan.disbursement;

import africa.nkwadoma.nkwadoma.domain.enums.constants.loan.disbursement.DisbursementRuleStatus;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.loanentity.disbursement.LoanDisbursementRuleEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface LoanDisbursementRuleRepository extends JpaRepository<LoanDisbursementRuleEntity,String> {

    List<LoanDisbursementRuleEntity> findAllByLoanEntity_IdAndDisbursementRuleEntity_Id(String loanEntityId, String disbursementRuleEntityId);

    @Query("""
        SELECT CASE WHEN COUNT(ldr) > 0 THEN false ELSE true END
        FROM LoanDisbursementRuleEntity ldr
        WHERE ldr.loanEntity.id = :loanId
          AND ldr.disbursementRuleStatus = africa.nkwadoma.nkwadoma.domain.enums.constants.loan.disbursement.DisbursementRuleStatus.EXECUTED
    """)
    boolean isDisbursementRuleRemovable(String loanId);
    @Modifying
    @Transactional
    @Query("""
        DELETE FROM LoanDisbursementRuleEntity ldr
        WHERE ldr.loanEntity.id = :loanId
    """)
    void removeDisbursementRuleFromLoan(String loanId);
}
