package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.testUtilities.data.TestData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Slf4j
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class WalletAdapterTest {

    private Wallet wallet;
    private String identity =  "83f744df-78a2-4db6-bb04-b81545e78e49";;
    @Autowired
    private WalletOutputPort walletOutputPort;

    @BeforeAll
    void setUp() {
        wallet = TestData.buildWallet(identity, WalletCreatedFor.LOANEE);
    }

    @Test
    void saveNullWallet() {
        assertThrows(MeedlException.class, () -> walletOutputPort.save(wallet));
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


    @AfterAll
    void tearDown() throws MeedlException {
        walletOutputPort.deleteByWalletId(wallet.getWalletId());
    }


}
