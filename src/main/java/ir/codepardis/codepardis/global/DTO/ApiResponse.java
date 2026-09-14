package ir.codepardis.codepardis.global.DTO;

import java.util.Map;

public record ApiResponse (
        boolean success,
        String text,
        Map<String, String> errors
) {
    public static ApiResponse success(String message) {
        return new ApiResponse(
                true,
                message,
                Map.of()
        );
    }
}

