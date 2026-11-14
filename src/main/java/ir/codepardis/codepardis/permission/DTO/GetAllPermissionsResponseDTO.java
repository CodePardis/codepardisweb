package ir.codepardis.codepardis.permission.DTO;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.Set;

public record GetAllPermissionsResponseDTO(
        @Schema(description = "permissions list",
                example = "list of all permissions",
                requiredMode = Schema.RequiredMode.REQUIRED)
        Set<GetPermissionResponseDTO> permissions
) {
}
