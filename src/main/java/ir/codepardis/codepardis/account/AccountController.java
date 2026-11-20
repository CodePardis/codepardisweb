package ir.codepardis.codepardis.account;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.security.CustomUserDetails;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Account", description = "Account Management")
@RestController
@RequestMapping("api/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @Operation(summary = "delete account")
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteAccount(@AuthenticationPrincipal CustomUserDetails user
    ) {
        {
            accountService.deleteAccount(user.getId());

            return ResponseEntity.ok(
                    ApiResponse.success("اکانت با موفقیت حذف شد")
            );
        }
    }
}
