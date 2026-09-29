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

    @PostMapping("createRole")
    public ResponseEntity<ApiResponse<Void>> createRole(
            @Valid@RequestBody CreateRoleRequestDTO request
    ){
        roleService.create(request);
        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت ساخته شد"));
    }

    @GetMapping("deleteRole/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteRole(
            @PathVariable Long id
    ){
        roleService.delete(id);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت حذف شد"));
    }

    @PostMapping("updateRole")
    public ResponseEntity<ApiResponse<Void>> updateRole(
            @Valid@RequestBody UpdateRoleRequestDTO request
    ){
        roleService.update(request);

        return ResponseEntity.ok(ApiResponse.success("نقش با موفقیت بروزرسانی شد"));
    }

    @GetMapping("getRole/{id}")
    public ResponseEntity<ApiResponse<GetRoleResponseDTO>> getRole(
            @PathVariable Long id
            ){

        return ResponseEntity.ok(ApiResponse.success(
                "نقش با موفقیت پیدا شد",
                roleService.get(id)
                ));
    }

    @PostMapping("getAllRoles")
    public ResponseEntity<ApiResponse<GetAllRolesResponseDTO>> getAllRoles(){

        return ResponseEntity.ok(ApiResponse.success(
                "تمامی نقش ها با موفقیت پیدا شدند",
                roleService.getAll()
        ));
    }

    @PostMapping("addPermission")
    public ResponseEntity<ApiResponse<Void>> addPermission(@RequestBody AddPermissionToRoleRequestDTO request){
        roleService.addPermission(request.id(),request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت اضافه شد"));
    }

    @PostMapping("removePermission")
    public ResponseEntity<ApiResponse<Void>> removePermission(@RequestBody RemovePermissionToRoleRequestDTO request){
        roleService.removePermission(request.id(),request.permissions());

        return ResponseEntity.ok(ApiResponse.success("مجوز با موفقیت حذف شد"));
    }
}

