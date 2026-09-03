package ir.codepardis.codepardis.contact;

import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRequestsRepository contactRequestsRepository;

    public ContactService(ContactRequestsRepository contactRequestsRepository) {
        this.contactRequestsRepository = contactRequestsRepository;
    }

    public void save(ContactRequestDTO request){
        var phoneNumber = normalizePhoneNumber(request.phoneNumber());

        var contact = ContactRequestsEntity.builder()
                .fullName(request.fullName())
                .email(request.email())
                .phoneNumber(phoneNumber)
                .plan(request.plan())
                .service(request.service())
                .description(request.description())
                .build();

        contactRequestsRepository.save(contact);
        System.out.println("its saved");
    }

    public String normalizePhoneNumber(String phone) {

        if (phone.startsWith("+98")) {
            return phone;
        }

        if (phone.startsWith("09")) {
            return "+98" + phone.substring(1);
        }

        if (phone.startsWith("9")) {
            return "+98" + phone;
        }

        return phone;
    }
}

