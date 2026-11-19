package ir.codepardis.codepardis.account;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import org.springframework.http.ResponseEntity;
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
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> register(@PathVariable Long id){
        accountService.deleteAccount(id);

        return ResponseEntity.ok(
                ApiResponse.success("اکانت با موفقیت حذف شد")
        );
    }
}
