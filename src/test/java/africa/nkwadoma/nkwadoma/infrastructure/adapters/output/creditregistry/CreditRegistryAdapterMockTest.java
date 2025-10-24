package africa.nkwadoma.nkwadoma.infrastructure.adapters.output.creditregistry;

import africa.nkwadoma.nkwadoma.domain.exceptions.MeedlException;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.CreditRegistryFindDetailResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.CreditRegistryLoginResponse;
import africa.nkwadoma.nkwadoma.infrastructure.adapters.output.data.response.CreditScoreResponse;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreditRegistryAdapterMockTest {
    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private CreditRegistryAdapter creditRegistryAdapter;

    private final String url = "https://mock-api/creditregistry";

    @BeforeEach
    void setUp() {
        RestTemplate mockTemplate = mock(RestTemplate.class);
        ReflectionTestUtils.setField(creditRegistryAdapter, "restTemplate", mockTemplate);
        ReflectionTestUtils.setField(creditRegistryAdapter, "url", "https://mock-api/creditregistry");

        this.restTemplate = mockTemplate;
    }

    @Test
    void getCustomerDetailsWithBvn() throws MeedlException {
        String bvn = "12345678901";
        String sessionCode = "123456";

        CreditRegistryFindDetailResponse expectedResponse = new CreditRegistryFindDetailResponse();
        ResponseEntity<CreditRegistryFindDetailResponse> responseEntity = ResponseEntity.ok(expectedResponse);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryFindDetailResponse.class))
        ).thenReturn(responseEntity);

        CreditRegistryFindDetailResponse result = creditRegistryAdapter.getCustomerDetails(bvn, sessionCode);

        assertNotNull(result);
        verify(restTemplate).exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryFindDetailResponse.class)
        );
    }
    @Test
    void getSessionCode() {
        String expectedSessionCode = "654321";
        CreditRegistryLoginResponse mockResponse = new CreditRegistryLoginResponse();
        mockResponse.setSessionCode(expectedSessionCode);

        ResponseEntity<CreditRegistryLoginResponse> responseEntity = ResponseEntity.ok(mockResponse);

        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryLoginResponse.class))
        ).thenReturn(responseEntity);

        String actualSessionCode = creditRegistryAdapter.getSessionCode();

        assertNotNull(actualSessionCode);
        assertEquals(expectedSessionCode, actualSessionCode);

        verify(restTemplate).exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryLoginResponse.class)
        );
    }

    @Test
    void getSessionCodeFailureCase() {
        when(restTemplate.exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryLoginResponse.class))
        ).thenThrow(new ResourceAccessException("Server not reachable"));

        String result = creditRegistryAdapter.getSessionCode();

        assertNull(result);
        verify(restTemplate).exchange(
                anyString(),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditRegistryLoginResponse.class)
        );
    }
    @Test
    void geCreditScoreWithRegistryId() throws MeedlException {
        CreditScoreResponse.SMARTScore smartScore = new CreditScoreResponse.SMARTScore();
        smartScore.setRegistryID("67890");
        smartScore.setGenericScore(400);

        CreditScoreResponse mockResponse = new CreditScoreResponse();
        mockResponse.setSmartScores(List.of(smartScore));

        ResponseEntity<CreditScoreResponse> mockEntity =
                new ResponseEntity<>(mockResponse, HttpStatus.OK);

        when(restTemplate.exchange(
                eq("https://mock-api/creditregistry/GetReport202"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditScoreResponse.class))
        ).thenReturn(mockEntity);

        creditRegistryAdapter.getCreditScoreWithRegistryId(List.of("12345"), "349392");

        verify(restTemplate, times(1)).exchange(
                eq("https://mock-api/creditregistry/GetReport202"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditScoreResponse.class)
        );
    }
    @Test
    void getCreditScoreWithBvnThatDoesNotExist() throws MeedlException {
        String bvn = "12345678901";
        String sessionCode = "SESSION-001";

        CreditRegistryAdapter spyAdapter = Mockito.spy(creditRegistryAdapter);

        doReturn(sessionCode).when(spyAdapter).getSessionCode();

        CreditRegistryFindDetailResponse mockResponse = new CreditRegistryFindDetailResponse();
        mockResponse.setSearchResult(Collections.emptyList());
        doReturn(mockResponse).when(spyAdapter).getCustomerDetails(eq(bvn), eq(sessionCode));

        int score = spyAdapter.getCreditScoreWithBvn(bvn);

        assertEquals(0, score);

        verify(spyAdapter, times(1)).getSessionCode();
        verify(spyAdapter, times(1)).getCustomerDetails(eq(bvn), eq(sessionCode));
    }
    @Test
    void getCreditScoreWithRegistryIdShouldReturnValidScore() throws MeedlException {
        String sessionCode = "903040";
        List<String> registryIds = List.of("REG-001", "REG-002");

        CreditScoreResponse.SMARTScore score1 = new CreditScoreResponse.SMARTScore();
        score1.setRegistryID("REG-001");
        score1.setGenericScore(700);

        CreditScoreResponse.SMARTScore score2 = new CreditScoreResponse.SMARTScore();
        score2.setRegistryID("REG-002");
        score2.setGenericScore(650);

        CreditScoreResponse mockResponse = new CreditScoreResponse();
        mockResponse.setSmartScores(List.of(score1, score2));

        ResponseEntity<CreditScoreResponse> mockEntity = new ResponseEntity<>(mockResponse, HttpStatus.OK);

        when(restTemplate.exchange(
                eq("https://mock-api/creditregistry/GetReport202"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditScoreResponse.class))
        ).thenReturn(mockEntity);

        int creditScore = creditRegistryAdapter.getCreditScoreWithRegistryId(registryIds, sessionCode);

        assertTrue(creditScore >= 0); // Just ensure it returns a valid score
        verify(restTemplate, times(1)).exchange(
                eq("https://mock-api/creditregistry/GetReport202"),
                eq(HttpMethod.POST),
                any(HttpEntity.class),
                eq(CreditScoreResponse.class)
        );
    }

    @ParameterizedTest
    @ValueSource(strings = {StringUtils.SPACE, StringUtils.EMPTY, "invalid values"})
    void getCreditScoreWithInvalidBvn(String bvn){
        assertThrows(MeedlException.class, ()-> creditRegistryAdapter.getCreditScoreWithBvn(bvn));
    }


    @ParameterizedTest
    @ValueSource(strings = {StringUtils.EMPTY, StringUtils.SPACE })
    void getCustomerDetailsWithInvalidSearchQuery(String searchQuery){
        assertThrows(MeedlException.class, ()-> creditRegistryAdapter.getCustomerDetails(searchQuery, "sessionCode"));
    }
    @ParameterizedTest
    @ValueSource(strings = {StringUtils.SPACE, StringUtils.EMPTY, "invalid values"})
    void getCreditScoreWithInvalidSessionCode(String invalidSessionCode){
        assertThrows(MeedlException.class, ()-> creditRegistryAdapter.getCreditScoreWithRegistryId(Collections.singletonList(""), invalidSessionCode));
    }
}
