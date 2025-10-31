package africa.nkwadoma.nkwadoma.application.ports.output.wallet;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;

public interface WalletBankDetailOutputPort {

    WalletBankDetail save(WalletBankDetail walletBankDetail) throws MeedlException;

    void deleteById(String id) throws MeedlException;

    boolean checkIfBankDetailHasBeenLinkedToWalletPreviously(String walletId, String bankName, String accountNumber) throws MeedlException;
}
