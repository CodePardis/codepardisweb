package ir.codepardis.codepardis.role;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.role.DTO.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Roles", description = "Role Management")
@RestController
@RequestMapping("api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @Operation(summary = "create a new role")
    @PreAuthorize("@permission.has('roles:create')")
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createRole(
            @Valid @RequestBody CreateRoleRequestDTO request
    ) {
        roleService.create(request);
        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت ساخته شد"));
    }

    @Operation(summary = "update a role")
    @PreAuthorize("@permission.has('roles:update')")
    @PatchMapping
    public ResponseEntity<ApiResponse<Void>> updateRole(
            @Valid @RequestBody UpdateRoleRequestDTO request
    ) {
        roleService.update(request);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت بروزرسانی شد"));
    }

    @Operation(summary = "find a role")
    @PreAuthorize("@permission.has('roles:read')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetRoleResponseDTO>> getRole(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(ApiResponse.success(
                "نقش با موفقیت پیدا شد",
                roleService.get(id)
        ));
    }

    @Operation(summary = "find all roles")
    @PreAuthorize("@permission.has('roles:read')")
    @GetMapping
    public ResponseEntity<ApiResponse<GetAllRolesResponseDTO>> getAllRoles() {

        return ResponseEntity.ok(ApiResponse.success(
                "تمامی نقش ها با موفقیت پیدا شدند",
                roleService.getAll()
        ));
    }

    @Operation(summary = "delete a role by id")
    @PreAuthorize("@permission.has('roles:delete')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRole(
            @PathVariable Long id
    ) {
        roleService.delete(id);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت حذف شد"));
    }

    @Operation(summary = "remove 1 or more permissions from a role")
    @PreAuthorize("@permission.has('roles:update') && @permission.has('permissions:update')")
    @DeleteMapping("/{roleId}/permissions")
    public ResponseEntity<ApiResponse<Void>> removePermission(
            @PathVariable Long roleId,
            @RequestBody RemovePermissionFromRoleRequestDTO request) {
        roleService.removePermission(roleId, request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت حذف شد"));
    }

    @Operation(summary = "add 1 or more permissions to a role")
    @PreAuthorize("@permission.has('roles:update') && @permission.has('permissions:update')")
    @PostMapping("/{roleId}/permissions")
    public ResponseEntity<ApiResponse<Void>> addPermission(
            @PathVariable Long roleId,
            @RequestBody AddPermissionToRoleRequestDTO request) {
        roleService.addPermission(roleId, request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت اضافه شد"));
    }
}

