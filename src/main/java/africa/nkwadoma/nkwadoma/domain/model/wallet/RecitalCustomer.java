package africa.nkwadoma.nkwadoma.domain.model.wallet;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
@Builder
public class RecitalCustomer {

    private String psuId;
    private String psuIdType;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String postcode;
    private String country;
}
