package africa.nkwadoma.nkwadoma.domain.service.wallet;

import africa.nkwadoma.nkwadoma.application.ports.input.walletManagement.WalletUseCase;
import africa.nkwadoma.nkwadoma.application.ports.output.bankdetail.BankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.identity.UserIdentityOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletBankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.identity.ActivationStatus;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.bankdetail.BankDetail;
import africa.nkwadoma.nkwadoma.domain.model.identity.UserIdentity;
import africa.nkwadoma.nkwadoma.domain.model.wallet.*;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class WalletService implements WalletUseCase {

    private final WalletOutputPort walletOutputPort;
    private final UserIdentityOutputPort userIdentityOutputPort;
    @Value("${recital.base.url}")
    private String recitalBaseUrl;
    @Value(("${recital.api.key}"))
    private String recitalApiKey;
    private final RestTemplate restTemplate = new RestTemplate();
    private final HttpHeaders headers =  new HttpHeaders();
    private final BankDetailOutputPort bankDetailOutputPort;
    private final WalletBankDetailOutputPort walletBankDetailOutputPort;


    @Override
    public Wallet viewWallet(String userId) throws MeedlException {
        MeedlValidator.validateUUID(userId,"User id cannot be invalid or empty");
        return walletOutputPort.findByIdentity(userId);
    }

    @Override
    public Wallet fundWallet(String userId, FundWallet fundWallet) throws MeedlException {
        MeedlValidator.validateUUID(userId,"User id cannot be invalid or empty");
        MeedlValidator.validateNegativeAmount(fundWallet.getAmount()," ");

        Wallet wallet = walletOutputPort.findByIdentity(userId);

        fundWallet.setAccountWalletId(wallet.getAccountId());
        fundWallet.setCurrency("NGN");

        setHeaders();
        HttpEntity<FundWallet> entity = new HttpEntity<>(fundWallet, headers);


        ResponseEntity<Wallet> response = restTemplate.exchange(
                recitalBaseUrl+"/wallets/account/"+fundWallet.getAccountWalletId()+"/fund",
                HttpMethod.POST,
                entity,
                Wallet.class
        );

        if (response.getStatusCode().is2xxSuccessful()) {
            if (ObjectUtils.isEmpty(response.getBody())) {
                log.info("Unable to fund wallet");
                throw new MeedlException("Unable to fund wallet");
            }
            log.info("Fund wallet funded successfully");
            return response.getBody();
        }else {
            return null;
        }

    }

    @Override
    public BigDecimal viewWalletBalance(String userId) throws MeedlException {
        MeedlValidator.validateUUID(userId,"User id cannot be invalid or empty");

        Wallet wallet = walletOutputPort.findByIdentity(userId);

        return null;
    }

    @Override
    public WalletBankDetail linkBankDetailsToWallet(Wallet wallet,String userId) throws MeedlException {
        MeedlValidator.validateAccountNumber(wallet.getAccountNumber(),"Account number cannot be empty");
        MeedlValidator.validateObjectInstance(wallet.getBankName(),"Bank name cannot be empty");

        UserIdentity userIdentity = userIdentityOutputPort.findById(userId);

        Wallet foundWallet = walletOutputPort.findByIdentity(userId);
        if (ObjectUtils.isEmpty(foundWallet)) {
            log.info("Unable to link bank details to wallet ==== ---==== cause wallet not found");
            throw new MeedlException("Loanee need to have a wallet before linking bank details");
        }

        checkIfThisBankDetailHasBeenLinkedWithThisWallet(wallet, foundWallet);

        BankDetail bankDetail = buildAndSaveWallet(wallet);

        WalletBankDetail walletBankDetail = buildAndSaveWalletBankDetail(bankDetail, foundWallet);

        createMandate(foundWallet, userIdentity, walletBankDetail);

        return walletBankDetail;
    }

    private void checkIfThisBankDetailHasBeenLinkedWithThisWallet(Wallet wallet, Wallet foundWallet) throws MeedlException {
        boolean hasThisBankDetailBeenLinkedToWalletPreviously =
                walletBankDetailOutputPort.checkIfBankDetailHasBeenLinkedToWalletPreviously(
                        foundWallet.getWalletId(), wallet.getBankName(), wallet.getAccountNumber());

        if (hasThisBankDetailBeenLinkedToWalletPreviously) {
            throw new MeedlException("Unable to link bank details to wallet, This exact bank detail has been linked");
        }
    }

    private BankDetail buildAndSaveWallet(Wallet wallet) throws MeedlException {
        BankDetail bankDetail = BankDetail.builder()
                .bankName(wallet.getBankName())
                .bankNumber(wallet.getAccountNumber())
                .activationStatus(ActivationStatus.ACTIVE)
                .build();

        bankDetail = bankDetailOutputPort.save(bankDetail);
        return bankDetail;
    }

    private WalletBankDetail buildAndSaveWalletBankDetail(BankDetail bankDetail, Wallet foundWallet) throws MeedlException {
        WalletBankDetail walletBankDetail = WalletBankDetail.builder()
                .bankDetail(bankDetail)
                .wallet(foundWallet)
                .dateLinked(LocalDateTime.now())
                .build();

        walletBankDetail =  walletBankDetailOutputPort.save(walletBankDetail);
        return walletBankDetail;
    }

    private void createMandate(Wallet wallet, UserIdentity userIdentity, WalletBankDetail walletBankDetail) {
        setHeaders();

        CreateMandate createMandate = CreateMandate.builder()
                .email(userIdentity.getEmail())
                .connectId(wallet.getConnectId())
                .accountWalletId(wallet.getAccountId())
                .callbackUrl("http://google.com")
                .build();

        log.info("Mandate request == ---- == {}",createMandate);

        HttpEntity<CreateMandate> entity = new HttpEntity<>(createMandate, headers);

        ResponseEntity<CreateMandateResponse> response = restTemplate.exchange(
                recitalBaseUrl+"/direct-debit/subaccount/consent",
                HttpMethod.POST,
                entity,
                CreateMandateResponse.class
        );

        if (response.getStatusCode().is2xxSuccessful()) {
            log.info("Mandate created successfully == -- == {}",response.getBody());
            walletBankDetail.setRedirectUrl(response.getBody().getData().getRedirectUrl());
        }else {
            log.info("unable to create mandate");
        }
    }


    private void setHeaders() {
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", recitalApiKey);
    }
}
