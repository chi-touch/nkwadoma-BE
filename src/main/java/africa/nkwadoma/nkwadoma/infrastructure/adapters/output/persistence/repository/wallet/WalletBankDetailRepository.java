package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.wallet;

import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletBankDetailEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface WalletBankDetailRepository extends JpaRepository<WalletBankDetailEntity, String> {


    @Query("""
    select case when count(walletBankDetail) = 1 THEN true ELSE false END
       from WalletBankDetailEntity walletBankDetail
           join WalletEntity wallet on wallet.id = walletBankDetail.wallet.walletId
           join BankDetailEntity bankDetail on bankDetail.id = walletBankDetail.bankDetail.id

           where wallet.walletId = :walletId and bankDetail.bankName = :bankName and bankDetail.bankNumber = :accountNumber       
    """)
    boolean checkIfBankDetailHasBeenLinkedToWalletPreviously(@Param("walletId") String walletId,
                                                             @Param("bankName") String bankName,
                                                             @Param("accountNumber") String accountNumber);
}
