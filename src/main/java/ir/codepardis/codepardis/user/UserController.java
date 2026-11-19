package ir.codepardis.codepardis.user;

import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Permissions", description = "Permission Management")
@RestController
@RequestMapping("/api/users")
public class UserController {
    // under work
    @DeleteMapping
    public ApiResponse<Void> deleteUser(){
        return null;
    }
}
