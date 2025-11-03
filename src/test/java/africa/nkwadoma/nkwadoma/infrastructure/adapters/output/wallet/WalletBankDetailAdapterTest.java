package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.wallet;


import africa.nkwadoma.nkwadoma.application.ports.output.bankdetail.BankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletBankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.bankdetail.BankDetail;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.WalletBankDetail;
import africa.nkwadoma.nkwadoma.testUtilities.data.TestData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Slf4j
public class WalletBankDetailAdapterTest {


    private Wallet wallet;
    private BankDetail bankDetail;
    private WalletBankDetail walletBankDetail;
    private String identity = UUID.randomUUID().toString();
    @Autowired
    private WalletOutputPort walletOutputPort;
    @Autowired
    private BankDetailOutputPort bankOutputPort;
    @Autowired
    private WalletBankDetailOutputPort walletBankDetailOutputPort;
    private String walletBankDetailId;



    @BeforeAll
    void setUp() throws MeedlException {
        wallet = TestData.buildWallet(identity, WalletCreatedFor.LOANEE);
        wallet = walletOutputPort.save(wallet);
        bankDetail = TestData.buildBankDetail();
        bankDetail = bankOutputPort.save(bankDetail);

        walletBankDetail = TestData.buildWalletBankDetail(wallet,bankDetail);
    }

    @Test
    void saveNullWalletBankDetail() {
        assertThrows(MeedlException.class, () -> walletBankDetailOutputPort.save(null));
    }


    @Test
    void saveWalletBankDetailWithNullWallet() {
        walletBankDetail.setWallet(null);
        assertThrows(MeedlException.class, () -> walletBankDetailOutputPort.save(walletBankDetail));
    }


    @Test
    void saveWalletBankDetailWithNullBankDetail() {
        walletBankDetail.setBankDetail(null);
        assertThrows(MeedlException.class, () -> walletBankDetailOutputPort.save(walletBankDetail));
    }


    @Order(1)
    @Test
    void checkIfBankDetailHasBeenLinkedToWalletPreviouslyReturnsFales() throws MeedlException {
        assertFalse(walletBankDetailOutputPort.checkIfBankDetailHasBeenLinkedToWalletPreviously(wallet.getWalletId(),
                bankDetail.getBankName(),bankDetail.getBankNumber()));
    }

    @Order(2)
    @Test
    void saveWalletBankDetail() {
        WalletBankDetail savedWallet = null;
        try {
            savedWallet = walletBankDetailOutputPort.save(walletBankDetail);
            walletBankDetailId = savedWallet.getId();
        }catch (MeedlException e) {
            log.error(e.getMessage());
        }
        assertNotNull(savedWallet);
        assertEquals(savedWallet.getWallet().getWalletId(),wallet.getWalletId());
    }

    @Order(3)
    @Test
    void checkIfBankDetailHasBeenLinkedToWalletPreviously() throws MeedlException {
        assertTrue(walletBankDetailOutputPort.checkIfBankDetailHasBeenLinkedToWalletPreviously(wallet.getWalletId(),
                bankDetail.getBankName(),bankDetail.getBankNumber()));
    }


    @AfterAll
    void tearDown() throws MeedlException {
        walletBankDetailOutputPort.deleteById(walletBankDetailId);
        walletOutputPort.deleteByWalletId(wallet.getWalletId());
        bankOutputPort.deleteById(bankDetail.getId());
    }
}
