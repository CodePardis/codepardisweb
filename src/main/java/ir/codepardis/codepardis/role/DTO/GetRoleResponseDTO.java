package ir.codepardis.codepardis.role.DTO;

import ir.codepardis.codepardis.permission.DTO.GetPermissionResponseDTO;

import java.util.Set;

public record GetRoleResponseDTO(
        Long id,
        String name,
        String description,
        Set<GetPermissionResponseDTO> permissions
) {
}
