package africa.nkwadoma.nkwadoma.domain.service.wallet;

import africa.nkwadoma.nkwadoma.application.ports.input.walletManagement.WalletUseCase;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.FundWallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class WalletService implements WalletUseCase {

    private final WalletOutputPort walletOutputPort;
    @Value("${recital.base.url}")
    private String recitalBaseUrl;
    @Value(("${recital.api.key}"))
    private String recitalApiKey;
    private final RestTemplate restTemplate = new RestTemplate();
    private final HttpHeaders headers =  new HttpHeaders();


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


    private void setHeaders() {
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", recitalApiKey);
    }
}
