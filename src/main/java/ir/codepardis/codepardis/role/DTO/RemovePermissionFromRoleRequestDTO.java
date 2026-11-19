package ir.codepardis.codepardis.role.DTO;

import java.util.Set;

public record RemovePermissionFromRoleRequestDTO(
        Set<String> permissions
) {}
