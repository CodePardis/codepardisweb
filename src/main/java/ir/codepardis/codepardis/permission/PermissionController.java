package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.permission.DTO.GetAllPermissionsResponseDTO;
import ir.codepardis.codepardis.permission.DTO.UpdatePermissionRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/permissions")
public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @GetMapping("createPermission/{resource}")
    public ResponseEntity<ApiResponse<Void>> createPermission(@PathVariable String resource) {
        permissionService.create(resource);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت ساخته شد"));
    }

    @GetMapping("deletePermission/{resource}")
    public ResponseEntity<ApiResponse<Void>> deletePermission(@PathVariable String resource) {
        permissionService.delete(resource);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت حذف شد"));
    }

    @PostMapping("updatePermission")
    public ResponseEntity<ApiResponse<Void>> updatePermission(@Valid @RequestBody UpdatePermissionRequestDTO request) {
        permissionService.update(request);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت بروزرسانی شد"));
    }

    @PostMapping("getAllPermissions")
    public ResponseEntity<ApiResponse<GetAllPermissionsResponseDTO>> getAllPermissions(){
        return ResponseEntity.ok(ApiResponse.success(
                "تمامی دسترسی ها با موفقیت پیدا شدند",
                permissionService.getAll()));
    }
}

