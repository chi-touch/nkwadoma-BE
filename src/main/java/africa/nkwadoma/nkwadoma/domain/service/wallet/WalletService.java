package africa.nkwadoma.nkwadoma.domain.service.wallet;

import africa.nkwadoma.nkwadoma.application.ports.input.walletManagement.WalletUseCase;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;


@Configuration
@RequiredArgsConstructor
public class WalletService implements WalletUseCase {

    private final WalletOutputPort walletOutputPort;

    @Override
    public Wallet viewWallet(String userId) throws MeedlException {
        MeedlValidator.validateUUID(userId,"User id cannot be invalid or empty");
        return walletOutputPort.findByIdentity(userId);
    }
}
