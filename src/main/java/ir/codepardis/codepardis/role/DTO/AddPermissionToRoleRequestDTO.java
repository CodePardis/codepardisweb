package ir.codepardis.codepardis.role.DTO;


import java.util.Set;

public record AddPermissionToRoleRequestDTO(
        Long id,
        Set<String> permissions
) {}

