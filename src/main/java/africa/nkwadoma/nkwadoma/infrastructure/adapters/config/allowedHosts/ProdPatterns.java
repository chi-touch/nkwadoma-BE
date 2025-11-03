package africa.nkwadoma.nkwadoma.infrastructure.adapters.config.allowedHosts;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("prod")
@Component
public class ProdPatterns implements AllowedHost{
    @Value("${cors-origins}")
    private String[] allowedOrigins;
    @Override
    public String[] getPatterns() {
        return allowedOrigins;
    }
}
