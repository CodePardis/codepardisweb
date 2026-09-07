package ir.codepardis.codepardis.contact;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContactRequestsRepository extends JpaRepository<ContactRequestsEntity, Long> {
    Optional<ContactRequestsEntity> findByEmail(String email);
}
