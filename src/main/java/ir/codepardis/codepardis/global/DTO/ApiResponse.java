package ir.codepardis.codepardis.global.DTO;

import java.util.Map;

public record ApiResponse<T> (
        boolean success,
        String text,
        T data,
        Map<String, String> errors
) {
    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>(
                true,
                message,
                null,
                Map.of()
        );
    }
    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(
                true,
                message,
                data,
                Map.of()
        );
    }

    public static <T> ApiResponse<T> error(String message, Map<String, String> errors) {
        return new ApiResponse<>(
                false,
                message,
                null,
                errors
        );
    }
}

