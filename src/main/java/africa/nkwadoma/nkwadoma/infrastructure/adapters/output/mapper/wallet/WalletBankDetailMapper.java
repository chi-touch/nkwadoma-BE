package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.wallet;


import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletBankDetailEntity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface WalletBankDetailMapper {


    WalletBankDetailEntity toWalletBankDetailEntity(WalletBankDetail walletBankDetail);

    WalletBankDetail toWalletBankDetail(WalletBankDetailEntity walletBankDetailEntity);
}
