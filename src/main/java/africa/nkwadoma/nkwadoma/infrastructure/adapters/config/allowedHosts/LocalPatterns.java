package africa.nkwadoma.nkwadoma.infrastructure.adapters.config.allowedHosts;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Profile("local")
@Component
public class LocalPatterns implements AllowedHost{
    @Value("${cors-origins}")
    private String[] allowedOrigins;
    @Override
    public String[] getPatterns() {
        System.out.println("Wig of seed : "+Arrays.toString(allowedOrigins));
        return allowedOrigins;
    }
}
