package dev.sivalabs.musings.config;

import dev.sivalabs.musings.users.AuthUtils;
import java.util.Optional;
import org.jspecify.annotations.NonNull;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;

@Configuration
@EnableJdbcAuditing
public class PersistenceConfig {

    @Bean
    public AuditorAware<Long> auditorProvider() {
        return new SpringSecurityAuditorAware();
    }

    static class SpringSecurityAuditorAware implements AuditorAware<Long> {

        @Override
        public @NonNull Optional<Long> getCurrentAuditor() {
            return Optional.ofNullable(AuthUtils.getCurrentUserId());
        }
    }
}
