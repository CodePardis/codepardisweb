package ir.codepardis.codepardis.permission;

import ir.codepardis.codepardis.global.exception.AlreadyExistsException;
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

    // CREATE
    @Test
    void create_shouldCreatePermission_whenPermissionDoesNotExist() {
        CreatePermissionRequestDTO request =
                new CreatePermissionRequestDTO("test");

        when(permissionRepository.existsByResource("test"))
                .thenReturn(false);

        permissionService.create(request);

        ArgumentCaptor<List<PermissionEntity>> captor =
                ArgumentCaptor.forClass(List.class);

        verify(permissionRepository).existsByResource("test");
        verify(permissionRepository).saveAll(captor.capture());

        List<PermissionEntity> permissions = captor.getValue();

        assertEquals(5, permissions.size());
    }

    @Test
    void create_shouldThrowException_whenPermissionAlreadyExist(){
        CreatePermissionRequestDTO request = new CreatePermissionRequestDTO(
                "test"
        );

        when(permissionRepository.existsByResource("test"))
                .thenReturn(true);

        assertThrows(
                AlreadyExistsException.class,
                () -> permissionService.create(request)
        );

        verify(permissionRepository).existsByResource("test");
        verify(permissionRepository, never()).saveAll(any());
    }

    // DELETE
    @Test
    void delete_shouldDeletePermission_whenPermissionExists_andNoRoleHasThisPermission() {
        DeletePermissionRequestDTO request = new DeletePermissionRequestDTO(
                "test"
        );

        when(permissionRepository.existsByResource("test"))
                .thenReturn(true);
        when(roleRepository.existsByPermissionsResource("test"))
                .thenReturn(false);

        permissionService.delete(request);

        verify(permissionRepository, times(5)).deleteByResource("test");
    }
}

