package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.ProviderResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.SubAccountResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletSubAccount;
import africa.nkwadoma.nkwadoma.domain.validation.MeedlValidator;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.mapper.wallet.WalletMapper;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.entity.wallet.WalletEntity;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.persistence.repository.wallet.WalletRepository;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Configuration
public class WalletAdapter implements WalletOutputPort {

    @Value("${recital.base.url}")
    private String recitalBaseUrl;
    @Value(("${recital.api.key}"))
    private String recitalApiKey;
    @Autowired
    private  WalletMapper walletMapper;
    @Autowired
    private  WalletRepository walletRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    private final HttpHeaders headers =  new HttpHeaders();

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

    @Override
    public Wallet createWallet(Wallet wallet) throws MeedlException {

        HttpEntity<Wallet> entity = new HttpEntity<>(wallet, headers);
        setHeaders();

        ResponseEntity<Wallet> response = restTemplate.exchange(
                recitalBaseUrl +"/wallets",
                HttpMethod.POST,
                entity,
                Wallet.class
        );
       if (response.getStatusCode().is2xxSuccessful()) {
           if (ObjectUtils.isEmpty(response.getBody())){
               log.info("Empty response gotten with creating wallet");
               throw new MeedlException("Empty response from wallet creation API");
           }
           log.info("Creating wallet successful {}",response.getBody());
           return response.getBody();
       }else {
           return null;
       }
    }

    private void setHeaders() {
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", recitalApiKey);
    }

    @Override
    public ProviderResponse getProviders() {
        setHeaders();

        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity<ProviderResponse> response = restTemplate.exchange(
                recitalBaseUrl +"/providers",
                HttpMethod.GET,
                entity,
                ProviderResponse.class
        );

        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        }else {
            return null;
        }
    }

    @Override
    public SubAccountResponse createSubWallet(WalletSubAccount walletSubAccount) {
        setHeaders();

        HttpEntity<WalletSubAccount> entity = new HttpEntity<>(walletSubAccount, headers);
        ResponseEntity<SubAccountResponse> response = restTemplate.exchange(
                recitalBaseUrl+"/wallets/account",
                HttpMethod.POST,
                entity,
                SubAccountResponse.class
        );
        if (response.getStatusCode().is2xxSuccessful()) {
            return response.getBody();
        }else {
            return null;
        }
    }

    @Override
    public Wallet findByIdentity(String userId) throws MeedlException {
        MeedlValidator.validateUUID(userId,"User id cannot be invalid or empty");
        WalletEntity walletEntity = walletRepository.findByIdentity(userId);
        return walletMapper.mapToWallet(walletEntity);
    }


}
