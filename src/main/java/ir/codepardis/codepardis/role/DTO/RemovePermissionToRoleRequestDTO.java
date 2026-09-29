package ir.codepardis.codepardis.role.DTO;

import java.util.Set;

public record RemovePermissionToRoleRequestDTO(
        Long id,
        Set<String> permissions
) {}
