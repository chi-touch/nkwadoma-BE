package africa.nkwadoma.nkwadoma.infrastructure.adapters.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class FlywayConfig {

    @Value("${flyway.needs.repair}")
    private boolean flywayNeedSRepair;


    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy() {
        return flyway -> {

            if (flywayNeedSRepair) {
                log.info("Flyway needs repair =========");
                flyway.repair();
            }

            flyway.migrate();
        };
    }
}
