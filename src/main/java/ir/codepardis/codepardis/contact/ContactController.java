package ir.codepardis.codepardis.contact;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/contacts")
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("createContact")
    public  ResponseEntity<ApiResponse> createContact(@Valid@RequestBody CreateContactRequestDTO request){
        contactService.create(request);

        return ResponseEntity.ok(
                new ApiResponse(
                        true,
                        "درخواست شما با موفقیت ارسال شد !",
                        Map.of()
                )
        );
    }

}
