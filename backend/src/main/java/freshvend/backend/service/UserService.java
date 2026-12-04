package freshvend.backend.service;

import freshvend.backend.entity.User;
import freshvend.backend.entity.Role;
import freshvend.backend.repository.UserRepository;
import freshvend.backend.repository.RoleRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Locale;
import java.util.Set;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserService currentUserService;

    public UserService(
            UserRepository userRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder,
            CurrentUserService currentUserService) {

        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.currentUserService = currentUserService;
    }

    @Transactional(readOnly = true)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    @Transactional
    public User createUser(
            String login,
            String password,
            String roleCode) {

        if (login == null || login.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Login is required");
        }

        login = login.trim().toLowerCase(Locale.ROOT);

        if (!login.matches("[a-z0-9_.-]{3,50}")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid login");
        }

        validatePassword(password);

        if (userRepository.existsByLogin(login)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Login already exists");
        }

        Role role = findRole(roleCode);

        User user = new User();

        user.setLogin(login);
        user.setPasswordHash(passwordEncoder.encode(password));
        user.setRole(role);
        user.setActive(true);

        return userRepository.save(user);
    }

    @Transactional
    public User updateRole(Long userId, String roleCode) {

        User user = findUser(userId);

        if (userId.equals(currentUserService.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot change your own role");
        }

        user.setRole(findRole(roleCode));

        return userRepository.save(user);
    }

    @Transactional
    public User updateActive(Long userId, Boolean active) {

        if (active == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Active status is required");
        }

        User user = findUser(userId);

        if (!active &&
                userId.equals(currentUserService.getUserId())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Cannot disable your own account");
        }

        user.setActive(active);

        return userRepository.save(user);
    }

    @Transactional
    public void resetPassword(Long userId, String password) {

        validatePassword(password);

        User user = findUser(userId);

        user.setPasswordHash(
                passwordEncoder.encode(password));

        userRepository.save(user);
    }

    private User findUser(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"));
    }

    private Role findRole(String roleCode) {

        if (roleCode == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Role is required");
        }

        String code = roleCode.trim()
                .toUpperCase(Locale.ROOT);

        if (!Set.of("ADMIN", "OPERATOR", "MAINTENANCE")
                .contains(code)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid role");
        }

        return roleRepository.findByCode(code)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Role not found"));
    }

    private void validatePassword(String password) {

        if (password == null
                || password.length() < 8
                || password.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
                ).length > 72) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid password length");
        }
    }
}