package africa.nkwadoma.nkwadoma.infrastructure.adapters.input.rest.data.response.loanManagement;


import africa.nkwadoma.nkwadoma.domain.enums.loanenums.LoanType;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

@Setter
@Getter
public class AllLoanProgressResponse {


    private String loanProgressId;
    private BigDecimal loanAmount;
    private BigDecimal amountOutstanding;
    private BigDecimal amountRepaid;
    private String organizationName;
    private LoanType loanType;
}
