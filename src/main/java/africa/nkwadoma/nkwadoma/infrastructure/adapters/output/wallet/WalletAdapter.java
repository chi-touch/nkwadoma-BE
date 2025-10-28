package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.wallet.WalletMapper;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletEntity;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.wallet.WalletRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


@Slf4j
@Component
@AllArgsConstructor
public class WalletAdapter implements WalletOutputPort {

    private final WalletMapper walletMapper;
    private final WalletRepository walletRepository;

    @Override
    public Wallet save(Wallet wallet) throws MeedlException {
        MeedlValidator.validateObjectInstance(wallet,"Wallet cannot be null or empty");
        WalletEntity walletEntity = walletMapper.mapToWalletEntity(wallet);
        walletRepository.save(walletEntity);
        return walletMapper.mapToWallet(walletEntity);
    }

    @Override
    public void deleteByWalletId(String walletId) throws MeedlException {
        MeedlValidator.validateUUID(walletId,"Wallet id cannot be empty or invalid");
        walletRepository.deleteById(walletId);
    }

}
