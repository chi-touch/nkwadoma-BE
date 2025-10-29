package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.ProviderResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.SubAccountResponse;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletSubAccount;
import africa.nkwadoma.nkwadoma.testUtilities.data.TestData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WalletAdapterTest {

    private Wallet wallet;
    private String identity =  "83f744df-78a2-4db6-bb04-b81545e78e49";
    private Wallet createdWallet;
    private WalletSubAccount walletSubAccount;

    @Autowired
    private WalletOutputPort walletOutputPort;

    @BeforeAll
    void setUp() {
        wallet = TestData.buildWallet(identity, WalletCreatedFor.LOANEE);
    }

    @Test
    void saveNullWallet() {
        assertThrows(MeedlException.class, () -> walletOutputPort.save(null));
    }

    @Test
    @Order(1)
    void saveWallet() {
        Wallet savedWallet = null;
        try {
            savedWallet = walletOutputPort.save(wallet);
        }catch (MeedlException e) {
            log.info(e.getMessage());
        }
        assertNotNull(savedWallet);
        assertEquals(identity, savedWallet.getIdentity());
    }


//    @Test
//    @Order(2)
    void createWalletOnRecital() {
        ProviderResponse providerResponse = walletOutputPort.getProviders();
        log.info(providerResponse.toString());
        assertNotNull(providerResponse);

            createdWallet = Wallet.builder()
               .alias("Test Wallet")
               .providerId(providerResponse.getData().get(0).getProviderId())
               .connectId(providerResponse.getData().get(0).getConnectID())
               .currencies(List.of("NGN"))
               .operations(List.of("COLLECTION"))
               .build();
       try {
           createdWallet = walletOutputPort.createWallet(createdWallet);
           log.info(createdWallet.toString());
       }catch (MeedlException e) {
           log.info(e.getMessage());
       }
       assertNotNull(createdWallet);
    }

//    @Test
//    @Order(3)
    void linkWalletToSubAccount() {
        walletSubAccount = TestData.buildWalletSubAccount(createdWallet.getWalletId(),true);

        SubAccountResponse response = walletOutputPort.createSubWallet(walletSubAccount);
        assertNotNull(response);
        assertEquals(response.getBankName(), createdWallet.getBankName());
        assertNotNull(response.getCustomerId());
    }

    @Test
    void findWalletByNullIdentity() {
        assertThrows(MeedlException.class, () -> walletOutputPort.findByIdentity(null));
    }

    @Test
    @Order(4)
    void findWalletByIdentity() {
        Wallet foundWallet = null;
        try{
            foundWallet = walletOutputPort.findByIdentity(wallet.getIdentity());
        }catch (MeedlException e) {
            log.info(e.getMessage());
        }
        assertNotNull(foundWallet);
        assertEquals(identity, foundWallet.getIdentity());
    }

    @AfterAll
    void tearDown() throws MeedlException {
        walletOutputPort.deleteByWalletId(wallet.getWalletId());
    }


}
