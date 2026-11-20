package ir.codepardis.codepardis.user;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.auth.RegisterRequestDTO;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Tag(name = "Permissions", description = "Permission Management")
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "delete a user soft or hard")
    @PreAuthorize("@permission.has('users:delete')")
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable Long id,
                                        @RequestParam UserDeleteType type){
        userService.delete(id, type);

        return new ApiResponse<>(
                true,
                "کاربر با موفقیت به طور " + type.getValue() + " حذف شد",
                null,
                Map.of()
        );
    }

    @Operation(summary = "get all users list")
    @PreAuthorize("@permission.has('users:read')")
    @GetMapping()
    public ApiResponse<List<GetUserResponseDTO>> getAllUsers(){

        return new ApiResponse<>(
                true,
                "تمام کاربران با موفقیت پیدا شدند",
                userService.getAll(),
                Map.of()
        );
    }

}
