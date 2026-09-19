<<<<<<< HEAD:src/main/java/ir/codepardis/codepardis/global/config/SecurityConfig.java
package ir.codepardis.codepardis.global.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/fonts/**",
                                "/error/**",
                                "/pages/**",
<<<<<<< HEAD
                                "/demos/**"
=======
                                "/api/**"
>>>>>>> origin/contacts
                        ).permitAll()
                        .anyRequest().permitAll()
                );



        return http.build();
    }
}
=======
package ir.codepardis.codepardis.globalConfig;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/",
                                "/css/**",
                                "/js/**",
                                "/images/**",
                                "/fonts/**",
                                "/error/**",
                                "/pages/**"
                        ).permitAll()
                        .anyRequest().permitAll()
                );

        return http.build();
    }
}
>>>>>>> 4c620c0 (Commit):src/main/java/ir/codepardis/codepardis/globalConfig/SecurityConfig.java
