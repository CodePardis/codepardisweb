package ir.codepardis.codepardis.role;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController()
@RequestMapping("api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping("createRole")
    public ResponseEntity<ApiResponse> createRole(@Valid@RequestBody CreateRoleRequestsDTO request){
        roleService.create(request);
        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت ساخته شد"));
    }

    @PostMapping("deleteRole")
    public ResponseEntity<ApiResponse> deleteRole(@Valid@RequestBody DeleteRoleRequestsDTO request){
        roleService.delete(request);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت حذف شد"));
    }
}

