package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.walletManagement;

import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.walletManagement.BankDetailRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.FundWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.LinkBankDetailResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.ViewWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.DurationTypeMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface WalletRestMapper {

    ViewWalletResponse toViewWalletResponse(Wallet wallet);

    FundWalletResponse mapToFundWalletResponse(Wallet wallet);

    @Mapping(target = "accountNumber", source = "bankNumber")
    Wallet mapBankDetailToWallet(BankDetailRequest bankDetailRequest);

    @Mapping(target = "walletId", source = "wallet.walletId")
    @Mapping(target = "bankName", source = "bankDetail.bankName")
    @Mapping(target = "accountNumber", source = "bankDetail.bankNumber")
    @Mapping(target = "bankDetailId", source = "bankDetail.id")
    LinkBankDetailResponse mapLinkBankDetailResponse(WalletBankDetail walletBankDetail);
}
