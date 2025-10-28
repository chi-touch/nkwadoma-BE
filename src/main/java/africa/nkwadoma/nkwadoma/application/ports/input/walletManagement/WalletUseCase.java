package africa.nkwadoma.nkwadoma.application.ports.input.walletManagement;


import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;

public interface WalletUseCase {
    Wallet viewWallet(String userId) throws MeedlException;
}
