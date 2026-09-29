package ir.codepardis.codepardis.role.DTO;

import jakarta.validation.constraints.NotNull;

public record UpdateRoleRequestDTO(
        @NotNull(message = "لطفا آیدی نقش مورد نظر را وارد کنید !")
        Long id,
        String name,
        String description
) {
}
