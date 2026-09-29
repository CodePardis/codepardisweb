package ir.codepardis.codepardis.permission.DTO;

import java.util.Set;

public record GetAllPermissionsResponseDTO(
        Set<GetPermissionResponseDTO> permissions
) {
}
