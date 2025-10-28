package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.wallet;

import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletEntity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface WalletMapper {


    WalletEntity mapToWalletEntity(Wallet wallet);

    Wallet mapToWallet(WalletEntity walletEntity);
}
