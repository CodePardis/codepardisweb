package ir.codepardis.codepardis.auth;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("register")
    public ResponseEntity<ApiResponse<Void>> register(@Valid @RequestBody RegisterRequestDTO request){
        authService.register(request);

        return ResponseEntity.ok(
                ApiResponse.success("ثبت نام با موفقیت انجام شد")
        );
    }

    @PostMapping("login")
    public ResponseEntity<ApiResponse<Void>> login(
            @Valid @RequestBody LoginRequestDTO request
    ) {
        authService.login(request);

        return ResponseEntity.ok(
                ApiResponse.success("ورود با موفقیت انجام شد")
        );
    }
}

