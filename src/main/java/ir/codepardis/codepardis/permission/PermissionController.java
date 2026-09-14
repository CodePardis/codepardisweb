package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("api/permissions")
public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PostMapping("createPermission")
    public ResponseEntity<ApiResponse> createPermission(@Valid @RequestBody CreatePermissionRequestDTO request) {
        permissionService.create(request);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت ساخته شد"));
    }

    @PostMapping("deletePermission")
    public ResponseEntity<ApiResponse> deletePermission(@Valid @RequestBody DeletePermissionRequestDTO request) {
        permissionService.delete(request);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت حذف شد"));
    }

    @PostMapping("updatePermission")
    public ResponseEntity<ApiResponse> updatePermission(@Valid @RequestBody UpdatePermissionRequestDTO request) {
        permissionService.update(request);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت بروزرسانی شد"));
    }
}

