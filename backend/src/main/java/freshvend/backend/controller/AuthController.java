package freshvend.backend.controller;

import freshvend.backend.repository.UserRepository;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;

    public AuthController(
            UserRepository userRepository,
            AuthenticationManager authenticationManager) {

        this.userRepository = userRepository;
        this.authenticationManager = authenticationManager;
    }

    public record LoginRequest(
            String login,
            String password) {
    }

    public record LoginResponse(
            Long userId,
            String login,
            String role) {
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken token) {
        return token;
    }

    @PostMapping("/login")
    public LoginResponse login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        if (request.login() == null
                || request.password() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Missing credentials");
        }

        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(
                                    request.login(),
                                    request.password()));

            var user = userRepository
                    .findByLogin(authentication.getName())
                    .orElseThrow();

            httpRequest.getSession(true);
            httpRequest.changeSessionId();

            httpRequest.getSession().setAttribute(
                    "ACCOUNT_PASSWORD_HASH",
                    user.getPasswordHash());

            var context = SecurityContextHolder.createEmptyContext();
            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);

            new HttpSessionSecurityContextRepository()
                    .saveContext(context, httpRequest, httpResponse);

            return new LoginResponse(
                    user.getId(),
                    user.getLogin(),
                    user.getRole().getCode());

        } catch (AuthenticationException ex) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Invalid credentials");
        }
    }

    @GetMapping("/me")
    public LoginResponse me(Authentication authentication) {

        if (authentication == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Login required");
        }

        var user = userRepository
                .findByLogin(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED));

        return new LoginResponse(
                user.getId(),
                user.getLogin(),
                user.getRole().getCode());
    }
}