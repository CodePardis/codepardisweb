package ir.codepardis.codepardis.contact;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRequestsRepository contactRequestsRepository;

    public ContactService(ContactRequestsRepository contactRequestsRepository) {
        this.contactRequestsRepository = contactRequestsRepository;
    }

    public void save(ContactRequestDTO request){
        var contact = ContactRequestsEntity.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .plan(request.plan())
                .service(request.service())
                .description(request.description())
                .build();

        contactRequestsRepository.save(contact);
        System.out.println("its saved");
    }
}

