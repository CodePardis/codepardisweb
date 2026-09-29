package ir.codepardis.codepardis.contact;

import ir.codepardis.codepardis.common.util.PhoneNumberUtils;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRequestsRepository contactRequestsRepository;

    public ContactService(ContactRequestsRepository contactRequestsRepository) {
        this.contactRequestsRepository = contactRequestsRepository;
    }

    public void create(CreateContactRequestDTO request){
        var phoneNumber = PhoneNumberUtils.normalize(request.phoneNumber());

        var contact = ContactRequestsEntity.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(phoneNumber)
                .plan(request.plan())
                .service(request.service())
                .description(request.description())
                .build();

        contactRequestsRepository.save(contact);
    }
}

