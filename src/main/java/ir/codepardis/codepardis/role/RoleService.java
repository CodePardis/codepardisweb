package ir.codepardis.codepardis.role;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.global.exception.ResourceInUseException;
import ir.codepardis.codepardis.permission.DTO.GetPermissionResponseDTO;
import ir.codepardis.codepardis.permission.PermissionEntity;
import ir.codepardis.codepardis.permission.PermissionRepository;
import ir.codepardis.codepardis.role.DTO.*;
import ir.codepardis.codepardis.user.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class RoleService {
    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;

    public RoleService(RoleRepository roleRepository,
                       PermissionRepository permissionRepository,
                       UserRepository userRepository) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.userRepository = userRepository;
    }

    public void create(CreateRoleRequestDTO request){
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

    public void delete(Long id){
        RoleEntity role = roleRepository.findById(id).orElseThrow(() -> new NotFoundException("نقشی با این مشخصات وجود ندارد !"));

        if (userRepository.existsByRole(role)){
            throw new ResourceInUseException("یک یا چند کاربر همچنان به این نقش وابسته اند !");
        }
    }

    public void update(UpdateRoleRequestDTO request){
        var role = roleRepository.findById(request.id()).orElseThrow(
                () -> new NotFoundException("نقش مورد نظر وجود ندارد !"));

        if (roleRepository.existsByNameAndIdNot(request.name(), role.getId())){
            throw new AlreadyExistsException("نقش دیگری با این نام از قبل وجود دارد !");
        }

        role.setName(request.name());
        role.setDescription(request.description());

        roleRepository.save(role);

    }

    public Set<GetPermissionResponseDTO> toPermissionResponseDTOs(Set<PermissionEntity> permissions){
        return permissions
                .stream()
                .map(permission -> new GetPermissionResponseDTO(
                        permission.getId(),
                        permission.getName()
                ))
                .collect(Collectors.toSet());
    }

    public GetRoleResponseDTO get(Long id){
        var role = roleRepository.findById(id).orElseThrow(
                () -> new NotFoundException("نقشی با این مشخصات پیدا نشد !")
        );

        GetRoleResponseDTO response = new GetRoleResponseDTO(
                role.getId(),
                role.getName(),
                role.getDescription(),
                toPermissionResponseDTOs(role.getPermissions())
        );

        return response;
    }

    public GetAllRolesResponseDTO getAll(){
        Set<GetRoleResponseDTO> roles = roleRepository.findAll()
                .stream()
                .map(role -> new GetRoleResponseDTO(
                        role.getId(),
                        role.getName(),
                        role.getDescription(),
                        toPermissionResponseDTOs(role.getPermissions())
                ))
                .collect(Collectors.toSet());

        return new GetAllRolesResponseDTO(roles);
    }

    @Transactional
    public void addPermission(Long id, Set<String> permissions) {
        var role = roleRepository.findById(id)
                .orElseThrow(
                        () -> new NotFoundException("نقشی با این مشخصات وجود ندارد !")
                );

        var foundPermissions = permissionRepository.findByNameIn(permissions);

        if (foundPermissions.size() != permissions.size()) {
            throw new NotFoundException("یک یا چند تا از مجوز های درخواستی وجود ندارند !");
        }

        var permissionsToAdd = foundPermissions.stream()
                .filter(permission -> !role.getPermissions().contains(permission))
                .collect(Collectors.toSet());

        role.getPermissions().addAll(permissionsToAdd);

        roleRepository.save(role);

    }

    @Transactional
    public void removePermission(Long id, Set<String> permissions){
        var role = roleRepository.findById(id)
                .orElseThrow(
                        () -> new NotFoundException("نقشی با این مشخصات وجود ندارد !")
                );

        var foundPermissions = permissionRepository.findByNameIn(permissions);

        if (foundPermissions.size() != permissions.size()) {
            throw new NotFoundException("یک یا چند تا از مجوز های درخواستی وجود ندارند !");
        }

        var permissionsToRemove = foundPermissions.stream()
                .filter(permission -> role.getPermissions().contains(permission))
                .collect(Collectors.toSet());

        role.getPermissions().removeAll(permissionsToRemove);

        roleRepository.save(role);

    }

    public RoleEntity getDefaultUserRole() {
        return roleRepository.findByName("USER")
                .orElseThrow(() -> new NotFoundException("نقش پیش فرض پیدا نشد !"));
    }
}

