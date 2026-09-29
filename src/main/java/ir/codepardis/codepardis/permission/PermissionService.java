package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.global.exception.ResourceInUseException;
import ir.codepardis.codepardis.permission.DTO.GetAllPermissionsResponseDTO;
import ir.codepardis.codepardis.permission.DTO.GetPermissionResponseDTO;
import ir.codepardis.codepardis.permission.DTO.UpdatePermissionRequestDTO;
import ir.codepardis.codepardis.role.DTO.GetAllRolesResponseDTO;
import ir.codepardis.codepardis.role.DTO.GetRoleResponseDTO;
import ir.codepardis.codepardis.role.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PermissionService {
    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;

    public PermissionService(PermissionRepository permissionRepository,
                             RoleRepository roleRepository) {
        this.permissionRepository = permissionRepository;
        this.roleRepository = roleRepository;
    }

    @Transactional
    public void create(String resource) {
        if (permissionRepository.existsByResource(resource)) {
            throw new AlreadyExistsException("این مجوز از قبل وجود دارد !");
        }

        List<PermissionEntity> permissions = new ArrayList<>();
        for (Operation op : Operation.values()) {
            String name = resource + ":" + op;
            var permission = PermissionEntity.builder()
                    .name(name)
                    .resource(resource)
                    .operation(op)
                    .build();
            permissions.add(permission);
        }
        permissionRepository.saveAll(permissions);
    }

    @Transactional
    public void delete(String resource) {
        if (roleRepository.existsByPermissionsResource(resource)) {
            throw new ResourceInUseException("دسترسی شما درحال استفاده است لطفا اول مجوز را باطل کنید !");
        }
        if (permissionRepository.existsByResource(resource)) {
            permissionRepository.deleteByResource(resource);
        } else {
            throw new NotFoundException("دسترسی مورد نظر وجود ندارد !");
        }
    }

    @Transactional
    public void update(UpdatePermissionRequestDTO request) {
        if (permissionRepository.existsByResource(request.oldResource())) {
            if (request.oldResource().equals(request.newResource())) {
                return;
            }
            if (permissionRepository.existsByResource(request.newResource())) {
                throw new AlreadyExistsException("منبعی با این نام از قبل وجود دارد !");
            }
            permissionRepository.updateResourceName(request.oldResource(),request.newResource());
            permissionRepository.updateResource(request.oldResource(), request.newResource());
        }else {
            throw new NotFoundException("منبع مورد نظر وجود ندارد !");
        }
    }

    public GetAllPermissionsResponseDTO getAll() {
        Set<GetPermissionResponseDTO> permissions = permissionRepository.findAll()
                .stream()
                .map(permission -> new GetPermissionResponseDTO(
                        permission.getId(),
                        permission.getName()
                ))
                .collect(Collectors.toSet());

        return new GetAllPermissionsResponseDTO(permissions);
    }
}

