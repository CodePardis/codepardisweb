package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.global.exception.ResourceInUseException;
import ir.codepardis.codepardis.role.RoleRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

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
    public void create(CreatePermissionRequestDTO request) {
        if (permissionRepository.existsByResource(request.resource())) {
            throw new AlreadyExistsException("این مجوز از قبل وجود دارد !");
        }

        List<PermissionEntity> permissions = new ArrayList<>();
        for (Operation op : Operation.values()) {
            String name = request.resource() + ":" + op;
            var permission = PermissionEntity.builder()
                    .name(name)
                    .resource(request.resource())
                    .operation(op)
                    .build();
            permissions.add(permission);
        }
        permissionRepository.saveAll(permissions);
    }

    @Transactional
    public void delete(DeletePermissionRequestDTO request) {
        if (roleRepository.existsByPermissionsResource(request.resource())) {
            throw new ResourceInUseException("دسترسی شما درحال استفاده است لطفا اول مجوز را باطل کنید !");
        }
        if (permissionRepository.existsByResource(request.resource())) {
            permissionRepository.deleteByResource(request.resource());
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
            permissionRepository.updateResource(request.oldResource(), request.newResource());
        }else {
            throw new NotFoundException("منبع مورد نظر وجود ندارد !");
        }
    }
}

