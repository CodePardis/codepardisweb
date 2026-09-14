package ir.codepardis.codepardis.permission;

import jakarta.validation.constraints.NotBlank;

public record DeletePermissionRequestDTO (
        @NotBlank(message = "لطفا دسترسی مورد نظر را انتخاب کنید !")
        String resource
){}

