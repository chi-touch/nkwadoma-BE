package africa.nkwadoma.nkwadoma.domain.service.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.wallet.FundWallet;
import africa.nkwadoma.nkwadoma.domain.model.wallet.Wallet;
import africa.nkwadoma.nkwadoma.testUtilities.data.TestData;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.context.TestPropertySource;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class WalletServiceTest {


    @InjectMocks
    private WalletService walletService;
    @Mock
    private WalletOutputPort walletOutputPort;
    @Mock
    private RestTemplate restTemplate;
    private FundWallet fundWallet;
    private Wallet wallet;
    private String id = UUID.randomUUID().toString();
    @Value("${recital.base.url}")
    private String recitalBaseUrl;


    @BeforeEach
    void setUp() {
        fundWallet = FundWallet.builder().amount(BigDecimal.valueOf(5000)).description("i don send am").build();
        wallet = TestData.buildWallet(id, WalletCreatedFor.LOANEE);
    }


    @Test
    void fundWalletWithNullUserId() {
        assertThrows(MeedlException.class,()-> walletService.fundWallet(null,fundWallet));
    }

    @Test
    void fundWalletWithInvalidUserId() {
        assertThrows(MeedlException.class,()-> walletService.fundWallet("in-valid",fundWallet));
    }

    @Test
    void fundWalletWithNegativeAmount() {
        fundWallet.setAmount(BigDecimal.valueOf(-5000));
        assertThrows(MeedlException.class,()-> walletService.fundWallet(id,fundWallet));
    }

}
