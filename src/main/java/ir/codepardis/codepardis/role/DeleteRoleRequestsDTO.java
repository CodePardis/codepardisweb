package ir.codepardis.codepardis.role;

import jakarta.validation.constraints.NotNull;

public record DeleteRoleRequestsDTO(
        @NotNull(message = "لطفا نقش مورد نظر را انتخاب کنید !")
        Long id
) {
}
