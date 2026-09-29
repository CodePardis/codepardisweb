package ir.codepardis.codepardis.role;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    boolean existsByPermissionsResource(String resource);
    boolean existsByName(String name);
    boolean existsById(Long id);
    boolean existsByNameAndIdNot(String name, Long id);
    Optional<RoleEntity> findByName(String name);
}
