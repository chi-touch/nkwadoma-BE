package africa.nkwadoma.nkwadoma.application.ports.output.wallet;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.ProviderResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.SubAccountResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletSubAccount;

public interface WalletOutputPort {
    Wallet save(Wallet wallet) throws MeedlException;

    void deleteByWalletId(String walletId) throws MeedlException;

    Wallet createWallet(Wallet wallet) throws MeedlException;

    ProviderResponse getProviders();

    SubAccountResponse createSubWallet(WalletSubAccount walletSubAccount);

    Wallet findByIdentity(String userId) throws MeedlException;
}
