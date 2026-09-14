package ir.codepardis.codepardis.permission;

import jakarta.validation.constraints.NotBlank;

public record UpdatePermissionRequestDTO (
        String oldResource,
        @NotBlank(message = "نام منبع جدید را وارد کنید")
        String newResource
){}