package ir.codepardis.codepardis.permission.DTO;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record UpdatePermissionRequestDTO(
        @Schema(
                description = "Current resource name",
                example = "article",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "لطفا نام منبع مورد نظر را وارد کنید")
        String oldResource,

        @Schema(
                description = "New resource name",
                example = "product",
                requiredMode = Schema.RequiredMode.REQUIRED
        )
        @NotBlank(message = "نام منبع جدید را وارد کنید")
        String newResource
) {}