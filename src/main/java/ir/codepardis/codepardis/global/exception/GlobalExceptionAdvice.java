package ir.codepardis.codepardis.global.exception;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice()
public class GlobalExceptionAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidateExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

            ApiResponse response = new ApiResponse(false,"خطا اعتبار سنجی !",errors);

            return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(AlreadyExistsException.class)
    public ResponseEntity<ApiResponse> handleAlreadyExistsException(
            AlreadyExistsException ex){
        ApiResponse response = new ApiResponse(false,ex.getMessage(),Map.of());

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(ResourceInUseException.class)
    public ResponseEntity<ApiResponse> handleResourceInUseException(
            ResourceInUseException ex
    ){
        ApiResponse response = new ApiResponse(false,ex.getMessage(),Map.of());

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFoundException(
            NotFoundException ex
    ){
        ApiResponse response = new ApiResponse(false,ex.getMessage(),Map.of());

        return ResponseEntity.badRequest().body(response);
    }


}