package ir.codepardis.codepardis.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.permission.DTO.GetAllPermissionsResponseDTO;
import ir.codepardis.codepardis.permission.DTO.UpdatePermissionRequestDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Permissions", description = "Permission Management")
@RestController
@RequestMapping("/api/permissions")
public class PermissionController {
    private final PermissionService permissionService;

    public PermissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @Operation(summary = "create a permission by resource")
    @PreAuthorize("@permission.has('permissions:create')")
    @PostMapping("/{resource}")
    public ResponseEntity<ApiResponse<Void>> createPermission(@PathVariable String resource) {
        permissionService.create(resource);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت ساخته شد"));
    }

    @Operation(summary = "find all permissions")
    @PreAuthorize("@permission.has('permissions:read')")
    @GetMapping
    public ResponseEntity<ApiResponse<GetAllPermissionsResponseDTO>> getAllPermissions(){
        return ResponseEntity.ok(ApiResponse.success(
                "تمامی دسترسی ها با موفقیت پیدا شدند",
                permissionService.getAll()));
    }

    @Operation(summary = "update a permission")
    @PreAuthorize("@permission.has('permissions:update')")
    @PatchMapping
    public ResponseEntity<ApiResponse<Void>> updatePermission(@Valid @RequestBody UpdatePermissionRequestDTO request) {
        permissionService.update(request);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت بروزرسانی شد"));
    }

    @Operation(summary = "delete a permission by resource")
    @PreAuthorize("@permission.has('permissions:delete')")
    @DeleteMapping("/{resource}")
    public ResponseEntity<ApiResponse<Void>> deletePermission(@PathVariable String resource) {
        permissionService.delete(resource);

        return ResponseEntity.ok(ApiResponse.success("دسترسی با موفقیت حذف شد"));
    }
}

