package africa.nkwadoma.nkwadoma.application.ports.input.walletManagement;


import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.FundWallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;

import java.math.BigDecimal;

public interface WalletUseCase {
    Wallet viewWallet(String userId) throws MeedlException;

    Wallet fundWallet(String userId, FundWallet fundWallet) throws MeedlException;

    BigDecimal viewWalletBalance(String userId) throws MeedlException;

    WalletBankDetail linkBankDetailsToWallet(Wallet wallet, String userId) throws MeedlException;
}
