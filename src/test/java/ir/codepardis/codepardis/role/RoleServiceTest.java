package ir.codepardis.codepardis.role;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.permission.PermissionRepository;
import ir.codepardis.codepardis.role.DTO.CreateRoleRequestDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class RoleServiceTest {

    @Mock
    private RoleRepository roleRepository;

    @Mock
    PermissionRepository permissionRepository;

    @InjectMocks
    private RoleService roleService;

    //region Create Tests

    CreateRoleRequestDTO CreateRequest = new CreateRoleRequestDTO(
            "test",
            "test",
            Set.of()
    );

    @Test
    void create_shouldCreateRole_whenRoleDoesNotExists(){

        when(roleRepository.existsByName(CreateRequest.name()))
                .thenReturn(false);

        roleService.create(CreateRequest);

        verify(roleRepository).save(any());
    }

    @Test
    void create_shouldThrowException_whenRoleAlreadyExist(){

        when(roleRepository.existsByName(CreateRequest.name()))
                .thenReturn(true);

        assertThrows(
                AlreadyExistsException.class,
                () ->roleService.create(CreateRequest)
        );

        verify(roleRepository).existsByName("test");
        verify(roleRepository,never()).save(any());
    }

    //endregion

    //region Delete Tests
    private Long id = 1L;

    @Test
    void delete_shouldDeleteRole_whenRoleExist(){

        when(roleRepository.existsById(id))
                .thenReturn(true);

        roleService.delete(id);

        verify(roleRepository).deleteById(id);
    }

    @Test
    void delete_shouldThrowException_whenRoleDoesNotExists(){

    }
    //endregion
}

