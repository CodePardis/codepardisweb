package ir.codepardis.codepardis.userProfile;

import ir.codepardis.codepardis.global.DTO.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("api/profiles")
public class UserProfileController {

    // Under construction
    @PostMapping(value = "addProfilePicture", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<Void>> addProfilePicture(@RequestParam("file") MultipartFile file){
        return ResponseEntity.ok(
                ApiResponse.success("عکس پروفایل با موفقیت اضافه شد")
        );
    }

    // Under construction
    @PostMapping(name = "updateProfile")
    public ResponseEntity<ApiResponse<Void>> updateProfile(@Valid @RequestBody UpdateProfileRequestDTO request){
        return ResponseEntity.ok(
                ApiResponse.success("عکس پروفایل با موفقیت اضافه شد")
        );
    }
}

