package africa.nkwadoma.nkwadoma.application.ports.output.wallet;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;

public interface WalletOutputPort {
    Wallet save(Wallet wallet) throws MeedlException;

    void deleteByWalletId(String walletId) throws MeedlException;
}
