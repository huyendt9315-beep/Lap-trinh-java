package freshvend.backend.config;

import freshvend.backend.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class AccountSessionFilter extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public AccountSessionFilter(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        Authentication authentication =
                SecurityContextHolder.getContext()
                        .getAuthentication();

        if (authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof
                        AnonymousAuthenticationToken)) {

            var user = userRepository
                    .findByLogin(authentication.getName());

            boolean valid = user.isPresent()
                    && Boolean.TRUE.equals(
                            user.get().getActive());

            if (valid) {

                String currentRole =
                        "ROLE_" + user.get().getRole().getCode();

                valid = authentication.getAuthorities()
                        .stream()
                        .anyMatch(authority ->
                                currentRole.equals(
                                        authority.getAuthority()));
            }

            if (valid) {

                var session = request.getSession(false);

                Object savedHash = session == null
                        ? null
                        : session.getAttribute(
                                "ACCOUNT_PASSWORD_HASH");

                valid = user.get().getPasswordHash()
                        .equals(savedHash);
            }

            if (!valid) {

                SecurityContextHolder.clearContext();

                var session = request.getSession(false);

                if (session != null) {
                    session.invalidate();
                }

                response.setStatus(
                        HttpServletResponse.SC_UNAUTHORIZED);

                return;
            }
        }

        filterChain.doFilter(request, response);
    }
}