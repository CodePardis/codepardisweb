package ir.codepardis.codepardis.role.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

public record AddPermissionToRoleRequestDTO(
        Long id,
        Set<String> permissions
) {}

