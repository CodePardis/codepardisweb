package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
import ir.codepardis.codepardis.global.exception.NotFoundException;
import ir.codepardis.codepardis.global.exception.ResourceInUseException;
import ir.codepardis.codepardis.permission.DTO.UpdatePermissionRequestDTO;
import ir.codepardis.codepardis.role.RoleRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PermissionServiceTest {
    @Mock
    private PermissionRepository permissionRepository;

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private PermissionService permissionService;

    private String resource = "test";

    //region Create Tests
    @Test
    void create_shouldCreatePermission_whenPermissionDoesNotExist() {

        when(permissionRepository.existsByResource(resource))
                .thenReturn(false);

        permissionService.create(resource);

        ArgumentCaptor<List<PermissionEntity>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(permissionRepository).existsByResource("test");
        verify(permissionRepository).saveAll(captor.capture());

        List<PermissionEntity> permissions = captor.getValue();

        assertEquals(5, permissions.size());
    }

    @Test
    void create_shouldThrowException_whenPermissionAlreadyExist(){

        when(permissionRepository.existsByResource(resource))
                .thenReturn(true);

        assertThrows(
                AlreadyExistsException.class,
                () -> permissionService.create(resource)
        );

        verify(permissionRepository).existsByResource(resource);
        verify(permissionRepository, never()).saveAll(any());
    }

    //endregion

    //region Delete Tests
    @Test
    void delete_shouldDeletePermission_whenPermissionExists_andNoRoleHasThisPermission() {

        when(permissionRepository.existsByResource(resource))
                .thenReturn(true);
        when(roleRepository.existsByPermissionsResource(resource))
                .thenReturn(false);

        permissionService.delete(resource);

        verify(permissionRepository).deleteByResource(resource);

    }

    @Test
    void delete_shouldThrowException_whenPermissionDoesNotExists(){

        when(permissionRepository.existsByResource(resource))
                .thenReturn(false);
        when(roleRepository.existsByPermissionsResource(resource))
                .thenReturn(false);

        assertThrows(
                NotFoundException.class,
                () -> permissionService.delete(resource)
        );

        verify(permissionRepository, never()).deleteByResource(resource);
    }

    @Test
    void delete_shouldThrowException_whenARoleHasThisPermission(){

        when(roleRepository.existsByPermissionsResource(resource))
                .thenReturn(true);

        assertThrows(
                ResourceInUseException.class,
                () -> permissionService.delete(resource)
        );

        verify(permissionRepository, never()).deleteByResource("test");
    }

    //endregion

    //region Update tests
    @Test
    void update_shouldUpdatePermission_whenNoConflict_andOldAndNewResourcesAreDifferent_andOldResourceExists(){
        UpdatePermissionRequestDTO request = new UpdatePermissionRequestDTO(
                "test",
                "test1"
        );

        when(permissionRepository.existsByResource(request.oldResource()))
                .thenReturn(true);
        when(permissionRepository.existsByResource(request.newResource()))
                .thenReturn(false);

        permissionService.update(request);

        verify(permissionRepository).updateResource(request.oldResource(),request.newResource());
    }
    //endregion
}

