package ir.codepardis.codepardis.role;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.permission.PermissionEntity;
import ir.codepardis.codepardis.permission.PermissionRepository;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RoleService {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;

    public RoleService(RoleRepository roleRepository,
                       PermissionRepository permissionRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
    }

    public void create(CreateRoleRequestsDTO request){
        if (roleRepository.existsByName(request.name())){
            throw new AlreadyExistsException("این نقش از قبل وجود دارد !");
        }

        Set<PermissionEntity> permissions = permissionRepository.findByNameIn(request.permissions());
        if (permissions.size() != request.permissions().size()){
            throw new NotFoundException("یک یا چند تا از مجوز های درخواستی شما وجود ندارد !");
        }

        var role = RoleEntity.builder()
                .name(request.name())
                .description(request.description())
                .permissions(permissions)
                .build();

        roleRepository.save(role);
    }

    public void delete(DeleteRoleRequestsDTO request){
        if (roleRepository.existsById(request.id())){
            roleRepository.deleteById(request.id());
        }else {
            throw new NotFoundException("نقشی با این مشخصات وجود ندارد !");
        }
    }
}

