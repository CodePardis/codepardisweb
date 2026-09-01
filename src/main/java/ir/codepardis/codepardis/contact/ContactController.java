package ir.codepardis.codepardis.contact;

import ir.codepardis.codepardis.common.annotation.ContactApi;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController()
@RequestMapping("/api/users")
@ContactApi
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("contactUs")
    public  ResponseEntity<ContactResponseDTO> contact(@Valid@RequestBody ContactRequestDTO request){
        contactService.save(request);

        return ResponseEntity.ok(
                new ContactResponseDTO(
                        true,
                        "درخواست شما با موفقیت ارسال شد !",
                        Map.of()
                )
        );
    }

}
