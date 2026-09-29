package ir.codepardis.codepardis.permission.DTO;

import jakarta.validation.constraints.NotBlank;

public record UpdatePermissionRequestDTO (
        @NotBlank(message = "لطفا نام منبع مورد نظر را وارد کنید 1")
        String oldResource,
        @NotBlank(message = "نام منبع جدید را وارد کنید !")
        String newResource
){}