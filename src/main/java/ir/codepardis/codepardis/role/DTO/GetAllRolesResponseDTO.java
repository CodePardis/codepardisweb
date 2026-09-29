package ir.codepardis.codepardis.role.DTO;

import java.util.Set;

public record GetAllRolesResponseDTO(
        Set<GetRoleResponseDTO> roles
) {
}
