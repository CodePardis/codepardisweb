package ir.codepardis.codepardis.role;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.role.DTO.*;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/roles")
public class RoleController {
    private final RoleService roleService;

    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createRole(
            @Valid@RequestBody CreateRoleRequestDTO request
    ){
        roleService.create(request);
        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت ساخته شد"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRole(
            @PathVariable Long id
    ){
        roleService.delete(id);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت حذف شد"));
    }

    @PatchMapping
    public ResponseEntity<ApiResponse<Void>> updateRole(
            @Valid@RequestBody UpdateRoleRequestDTO request
    ){
        roleService.update(request);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت بروزرسانی شد"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GetRoleResponseDTO>> getRole(
            @PathVariable Long id
            ){

        return ResponseEntity.ok(ApiResponse.success(
                "نقش با موفقیت پیدا شد",
                roleService.get(id)
                ));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<GetAllRolesResponseDTO>> getAllRoles(){

        return ResponseEntity.ok(ApiResponse.success(
                "تمامی نقش ها با موفقیت پیدا شدند",
                roleService.getAll()
        ));
    }

    @PostMapping("/{roleId}/permissions")
    public ResponseEntity<ApiResponse<Void>> addPermission(
            @PathVariable Long roleId,
            @RequestBody AddPermissionToRoleRequestDTO request){
        roleService.addPermission(roleId, request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت اضافه شد"));
    }

    @DeleteMapping("/{roleId}/permissions")
    public ResponseEntity<ApiResponse<Void>> removePermission(
            @PathVariable Long roleId,
            @RequestBody RemovePermissionToRoleRequestDTO request){
        roleService.removePermission(roleId, request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت حذف شد"));
    }
}

