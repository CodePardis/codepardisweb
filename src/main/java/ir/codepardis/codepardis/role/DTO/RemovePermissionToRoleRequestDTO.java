package ir.codepardis.codepardis.role.DTO;

import java.util.Set;

public record RemovePermissionToRoleRequestDTO(
        Set<String> permissions
) {}
