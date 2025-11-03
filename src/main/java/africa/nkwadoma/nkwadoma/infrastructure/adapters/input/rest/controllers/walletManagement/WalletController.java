package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.controllers.walletManagement;

import africa.nkwadoma.nkwadoma.application.ports.input.walletManagement.WalletUseCase;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.FundWallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.walletManagement.BankDetailRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.request.walletManagement.FundWalletRequest;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.appResponse.ApiResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.FundWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.LinkBankDetailResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.walletResponse.ViewWalletResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.mapper.walletManagement.WalletRestMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

import static africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.message.wallet.WalletMessages.BANK_DETAIL_LINKED_WALLET;
import static africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.message.wallet.WalletMessages.VIEW_WALLET;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("wallet/")
public class WalletController {

//
//    @Autowired
//    private WalletUseCase walletUseCase;
//    @Autowired
//    private WalletRestMapper walletRestMapper;
//
//    @GetMapping("view")
//    @PreAuthorize("hasRole('LOANEE')")
//    public ResponseEntity<ApiResponse<?>> viewWallet(@AuthenticationPrincipal Jwt meedlUser) throws MeedlException {
//
//        Wallet wallet = walletUseCase.viewWallet(meedlUser.getClaimAsString("sub"));
//        ViewWalletResponse viewWalletResponse = walletRestMapper.toViewWalletResponse(wallet);
//
//        ApiResponse<ViewWalletResponse> apiResponse = ApiResponse.<ViewWalletResponse>builder()
//                .data(viewWalletResponse)
//                .message(VIEW_WALLET)
//                .statusCode(HttpStatus.CREATED.toString())
//                .build();
//        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
//    }
//
//
//    @PostMapping("fund")
//    @PreAuthorize("hasRole('LOANEE')")
//    public ResponseEntity<ApiResponse<?>> fundWallet(@AuthenticationPrincipal Jwt meedlUser,
//                                                     @RequestBody FundWalletRequest fundWalletRequest) throws MeedlException {
//
//        FundWallet fundWallet = FundWallet.builder()
//                .description(fundWalletRequest.getDescription()).amount(fundWalletRequest.getAmount())
//                .build();
//        Wallet wallet = walletUseCase.fundWallet(meedlUser.getClaimAsString("sub"),fundWallet);
//        FundWalletResponse fundWalletResponse = walletRestMapper.mapToFundWalletResponse(wallet);
//        ApiResponse<FundWalletResponse> apiResponse = ApiResponse.<FundWalletResponse>builder()
//                .data(fundWalletResponse)
//                .message("Authorization URL created")
//                .statusCode(HttpStatus.CREATED.toString())
//                .build();
//        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
//    }
//
//
//    @PostMapping("link/bank/detail")
//    @PreAuthorize("hasRole('LOANEE')")
//    public ResponseEntity<ApiResponse<?>> linkBankDetailToWallet(@AuthenticationPrincipal Jwt meedlUser,
//                                                             @RequestBody BankDetailRequest bankDetailRequest) throws MeedlException {
//
//        Wallet wallet = walletRestMapper.mapBankDetailToWallet(bankDetailRequest);
//        WalletBankDetail walletBankDetail = walletUseCase.linkBankDetailsToWallet(wallet,meedlUser.getClaimAsString("sub"));
//        LinkBankDetailResponse linkBankDetailResponse = walletRestMapper.mapLinkBankDetailResponse(walletBankDetail);
//
//        ApiResponse<LinkBankDetailResponse> apiResponse = ApiResponse.<LinkBankDetailResponse>builder()
//                .data(linkBankDetailResponse)
//                .message(BANK_DETAIL_LINKED_WALLET)
//                .statusCode(HttpStatus.CREATED.toString())
//                .build();
//        return new ResponseEntity<>(apiResponse, HttpStatus.CREATED);
//    }


}
