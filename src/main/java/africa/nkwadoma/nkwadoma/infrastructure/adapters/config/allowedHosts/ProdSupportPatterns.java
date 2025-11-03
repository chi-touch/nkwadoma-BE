package africa.nkwadoma.nkwadoma.infrastructure.adapters.config.allowedHosts;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("prodsupport")
@Component
public class ProdSupportPatterns implements AllowedHost{
    @Value("${cors-origins}")
    private String[] allowedOrigins;
    @Override
    public String[] getPatterns() {
        return allowedOrigins;
    }
}
