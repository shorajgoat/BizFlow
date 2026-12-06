package com.himal.jewellery.user;

import com.himal.jewellery.exception.ApiResponse;
import com.himal.jewellery.exception.UserNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserAdminController {

    private final UserRepository userRepository;

    public UserAdminController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/staff")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Page<UserResponseDto>>> getStaff(Pageable pageable) {
        return ResponseEntity.ok(new ApiResponse<>(200, "Staff fetched",
                userRepository.findByRole("STAFF", pageable).map(UserResponseDto::new)));
    }

    @PatchMapping("/{id}/active")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<UserResponseDto>> setActive(
            @PathVariable Long id,
            @RequestParam boolean active) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
        user.setActive(active);
        return ResponseEntity.ok(new ApiResponse<>(
                HttpStatus.OK.value(),
                active ? "User activated" : "User deactivated",
                new UserResponseDto(userRepository.save(user))));
    }
}
