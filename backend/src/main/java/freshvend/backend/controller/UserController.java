package freshvend.backend.controller;

import freshvend.backend.entity.User;
import freshvend.backend.service.UserService;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<UserResponse> getAllUsers() {

        return service.getAllUsers()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @GetMapping("/roles")
    public List<RoleResponse> getAllRoles() {

        return service.getAllRoles()
                .stream()
                .map(role -> new RoleResponse(
                        role.getId(),
                        role.getCode()))
                .toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(
            @RequestBody CreateUserRequest request) {

        User user = service.createUser(
                request.login(),
                request.password(),
                request.role());

        return toResponse(user);
    }

    @PatchMapping("/{userId}/role")
    public UserResponse updateRole(
            @PathVariable Long userId,
            @RequestBody RoleRequest request) {

        return toResponse(
                service.updateRole(
                        userId,
                        request.role()));
    }

    @PatchMapping("/{userId}/active")
    public UserResponse updateActive(
            @PathVariable Long userId,
            @RequestBody ActiveRequest request) {

        return toResponse(
                service.updateActive(
                        userId,
                        request.active()));
    }

    @PatchMapping("/{userId}/password")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void resetPassword(
            @PathVariable Long userId,
            @RequestBody PasswordRequest request) {

        service.resetPassword(
                userId,
                request.password());
    }

    private UserResponse toResponse(User user) {

        return new UserResponse(
                user.getId(),
                user.getLogin(),
                user.getRole().getCode(),
                user.getActive());
    }

    public record CreateUserRequest(
            String login,
            String password,
            String role) {
    }

    public record RoleRequest(
            String role) {
    }

    public record ActiveRequest(
            Boolean active) {
    }

    public record PasswordRequest(
            String password) {
    }

    public record UserResponse(
            Long userId,
            String login,
            String role,
            Boolean active) {
    }

    public record RoleResponse(
            Long id,
            String code) {
    }
}