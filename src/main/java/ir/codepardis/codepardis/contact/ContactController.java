package ir.codepardis.codepardis.contact;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Contacts",description = "Contact Management")
@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @Operation(summary = "create a contact")
    @PostMapping
    public  ResponseEntity<ApiResponse<Void>> createContact(@Valid@RequestBody CreateContactRequestDTO request){
        contactService.create(request);

        return ResponseEntity.ok(ApiResponse.success("درخواست تماس با ما با موفقیت ارسال شد"));
    }

}
