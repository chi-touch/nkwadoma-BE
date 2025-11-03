package africa.nkwadoma.nkwadoma.domain.service.wallet;

import africa.nkwadoma.nkwadoma.application.ports.output.bankdetail.BankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.identity.UserIdentityOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletBankDetailOutputPort;
import africa.nkwadoma.nkwadoma.application.ports.output.wallet.WalletOutputPort;
import africa.nkwadoma.nkwadoma.domain.enums.WalletCreatedFor;
import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.domain.model.bankdetail.BankDetail;
import africa.nkwadoma.nkwadoma.domain.model.identity.UserIdentity;
import africa.nkwadoma.nkwadoma.domain.model.wallet.*;
import africa.nkwadoma.nkwadoma.testUtilities.data.TestData;
import org.springframework.beans.factory.annotation.Value;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class WalletServiceTest {


    @InjectMocks
    private WalletService walletService;
    @Mock
    private WalletOutputPort walletOutputPort;
    @Mock
    private WalletBankDetailOutputPort walletBankDetailOutputPort;
    @Mock
    private BankDetailOutputPort bankDetailOutputPort;
    @Mock
    private UserIdentityOutputPort userIdentityOutputPort;
    @Mock
    private RestTemplate restTemplate;
    private FundWallet fundWallet;
    private Wallet wallet;
    private String id = UUID.randomUUID().toString();
    private BankDetail bankDetail;
    private WalletBankDetail walletBankDetail;
    private UserIdentity userIdentity;

    @BeforeEach
    void setUp() {
        fundWallet = FundWallet.builder().amount(BigDecimal.valueOf(5000)).description("i don send am").build();
        wallet = TestData.buildWallet(id, WalletCreatedFor.LOANEE);
        bankDetail = TestData.buildBankDetail();
        wallet.setConnectId("CON-JBLI66K92YMZ0LZ1L1JDB15D0A");
        wallet.setAccountId("aa49e3c2-3581-4ddd-9a30-4df96517c137");
        walletBankDetail = TestData.buildWalletBankDetail(wallet,bankDetail);
        userIdentity = TestData.createTestUserIdentity("email@gmail.com");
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

    @Test
    void linkBankDetailsToWallet() throws MeedlException {
        ReflectionTestUtils.setField(walletService, "recitalBaseUrl", "http://mock-api");
        ReflectionTestUtils.setField(walletService, "recitalApiKey", "MOCK_KEY");

        WalletBankDetail savedWalletBankDetail = null;

        when(userIdentityOutputPort.findById(id)).thenReturn(userIdentity);
        when(walletOutputPort.findByIdentity(id)).thenReturn(wallet);
        when(walletBankDetailOutputPort.checkIfBankDetailHasBeenLinkedToWalletPreviously(
                wallet.getWalletId(), wallet.getBankName(), wallet.getAccountNumber()))
                .thenReturn(false);
        when(bankDetailOutputPort.save(any(BankDetail.class))).thenReturn(bankDetail);
        when(walletBankDetailOutputPort.save(any(WalletBankDetail.class))).thenReturn(walletBankDetail);

        CreateMandateResponse responseBody = new CreateMandateResponse();
        CreateMandate data = CreateMandate.builder()
                .redirectUrl("http://google.com/redirect")
                .build();
        responseBody.setData(data);

        ResponseEntity<CreateMandateResponse> mockResponse =
                new ResponseEntity<>(responseBody, HttpStatus.OK);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreateMandateResponse.class)
        )).thenReturn(mockResponse);

        savedWalletBankDetail = walletService.linkBankDetailsToWallet(wallet, id);

        assertNotNull(savedWalletBankDetail);
        verify(walletBankDetailOutputPort).save(any(WalletBankDetail.class));
        verify(bankDetailOutputPort).save(any(BankDetail.class));
    }




    @Test
    void cannotLinkSameBankDetailsToWalletTwice() throws MeedlException {
        when(userIdentityOutputPort.findById(id)).thenReturn(userIdentity);
            when(walletOutputPort.findByIdentity(id)).thenReturn(wallet);
            when(walletBankDetailOutputPort.checkIfBankDetailHasBeenLinkedToWalletPreviously(wallet.getWalletId()
                    ,wallet.getBankName(),wallet.getAccountNumber())).thenReturn(true);
            MeedlException exception = assertThrows(MeedlException.class, () ->
                    walletService.linkBankDetailsToWallet(wallet,id));
        assertTrue(exception.getMessage().contains("This exact bank detail has been linked"));
        verify(bankDetailOutputPort, never()).save(any(BankDetail.class));
        verify(walletBankDetailOutputPort, never()).save(any(WalletBankDetail.class));
    }

}
