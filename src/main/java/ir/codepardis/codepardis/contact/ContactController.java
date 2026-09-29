package ir.codepardis.codepardis.contact;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("createContact")
    public  ResponseEntity<ApiResponse<Void>> createContact(@Valid@RequestBody CreateContactRequestDTO request){
        contactService.create(request);

        return ResponseEntity.ok(ApiResponse.success("درخواست تماس با ما با موفقیت ارسال شد"));
    }

}
