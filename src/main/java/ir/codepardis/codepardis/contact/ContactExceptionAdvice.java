package ir.codepardis.codepardis.contact;

import ir.codepardis.codepardis.common.annotation.ContactApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice(annotations = ContactApi.class)
public class ContactExceptionAdvice {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ContactResponseDTO> handleValidateExceptions(
            MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

            ContactResponseDTO response = new ContactResponseDTO(false,"درخواست شما با خطا مواجه شد !",errors);

        System.out.println("you have a error dumb ass");

        for (Map.Entry<String, String> entry : errors.entrySet()) {
            System.out.println(entry.getKey());
            System.out.println(entry.getValue());
        }

            return ResponseEntity.badRequest().body(response);
    }
}