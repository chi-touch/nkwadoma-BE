package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.walletManagement;

import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.FundWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.ViewWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.DurationTypeMapper;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface WalletRestMapper {

    ViewWalletResponse toViewWalletResponse(Wallet wallet);

    FundWalletResponse mapToFundWalletResponse(Wallet wallet);
}
