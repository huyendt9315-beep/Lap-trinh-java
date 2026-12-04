package freshvend.backend.config;

import freshvend.backend.repository.UserRepository;
import org.springframework.security.web.access.intercept.AuthorizationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@Profile("demo")
public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(
            UserDetailsService userDetailsService,
            PasswordEncoder passwordEncoder) {

        var provider = new DaoAuthenticationProvider(
                userDetailsService);

        provider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(provider);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            UserRepository userRepository) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                    "/",
                    "/FreshVend_API.html",
                    "/favicon.ico",
                    "/images/**",
                    "/*.jpg",
                    "/*.png",
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**",
                    "/api/v1/auth/login",
                    "/api/v1/auth/csrf"
                ).permitAll()

                .requestMatchers(HttpMethod.GET,
                    "/api/v1/machines/*/catalog",
                    "/api/v1/orders/*"
                ).permitAll()

                .requestMatchers(HttpMethod.POST,
                    "/api/v1/machines/*/orders",
                    "/api/v1/orders/*/payments",
                    "/api/v1/orders/*/dispenses",
                    "/api/v1/gateway/payment-events",
                    "/api/v1/machines/*/dispense-events"
                ).permitAll()

                .requestMatchers("/api/v1/auth/me")
                    .authenticated()

                .requestMatchers("/api/v1/reports/**",
                    "/api/v1/refunds/**",
                    "/api/v1/users/**")
                    .hasRole("ADMIN")

                .requestMatchers("/api/v1/products/**",
                    "/api/v1/slots/**",
                    "/api/v1/lots/**",
                    "/api/v1/machines/*/slots")
                    .hasAnyRole("ADMIN", "OPERATOR")

                .requestMatchers(HttpMethod.PUT,
                    "/api/v1/machines/*/cold-chain")
                    .hasAnyRole("ADMIN", "MAINTENANCE")

                .requestMatchers(HttpMethod.POST,
                    "/api/v1/alerts/*/resolution",
                    "/api/v1/machines/*/telemetry")
                    .hasAnyRole("ADMIN", "MAINTENANCE")

                .requestMatchers(HttpMethod.GET,
                    "/api/v1/machines",
                    "/api/v1/machines/*/telemetry",
                    "/api/v1/machines/*/alerts")
                    .hasAnyRole(
                        "ADMIN", "OPERATOR", "MAINTENANCE")

                .requestMatchers(
                    "/api/v1/machines/*/commands")
                    .hasAnyRole("ADMIN", "MAINTENANCE")

                .anyRequest().denyAll()
            )

            .exceptionHandling(ex -> ex
                .authenticationEntryPoint(
                    (request, response, error) ->
                        response.setStatus(401))
                .accessDeniedHandler(
                    (request, response, error) ->
                        response.setStatus(403))
            )

            .logout(logout -> logout
                .logoutUrl("/api/v1/auth/logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .logoutSuccessHandler(
                    (request, response, authentication) ->
                        response.setStatus(200))
            );

        http.addFilterBefore(
                new AccountSessionFilter(userRepository),
                AuthorizationFilter.class);

        return http.build();
    }
}