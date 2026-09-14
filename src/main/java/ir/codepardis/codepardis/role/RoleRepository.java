package ir.codepardis.codepardis.role;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    boolean existsByPermissionsResource(String resource);
    boolean existsByName(String name);
    boolean existsById(Long id);
}
