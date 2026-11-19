package ir.codepardis.codepardis.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.session.SessionRegistry;
import org.springframework.security.core.session.SessionRegistryImpl;
import org.springframework.security.web.authentication.session.*;
import org.springframework.security.web.session.HttpSessionEventPublisher;

import java.util.List;

@Configuration
public class SessionConfig {

    @Bean
    public SessionRegistry sessionRegistry() {
        return new SessionRegistryImpl();
    }

    @Bean
    public HttpSessionEventPublisher httpSessionEventPublisher() {
        return new HttpSessionEventPublisher();
    }

    @Bean
    public SessionAuthenticationStrategy sessionAuthenticationStrategy(
            SessionRegistry sessionRegistry
    ) {
        ConcurrentSessionControlAuthenticationStrategy concurrentStrategy =
                new ConcurrentSessionControlAuthenticationStrategy(sessionRegistry);

        concurrentStrategy.setMaximumSessions(1);
        concurrentStrategy.setExceptionIfMaximumExceeded(false);

        return new CompositeSessionAuthenticationStrategy(
                List.of(
                        concurrentStrategy,
                        new SessionFixationProtectionStrategy(),
                        new RegisterSessionAuthenticationStrategy(sessionRegistry)
                )
        );
    }
}
