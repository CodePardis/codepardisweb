package ir.codepardis.codepardis.permission;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Set;

public interface PermissionRepository extends JpaRepository<PermissionEntity, Long> {
    boolean existsByResource(String resource);
    long deleteByResource(String resource);
    Set<PermissionEntity> findByNameIn(Set<String> names);
    @Modifying
    @Query("""
    UPDATE PermissionEntity p
    SET p.resource = :newResource
    WHERE p.resource = :oldResource
""")
    int updateResource(
            @Param("oldResource") String oldResource,
            @Param("newResource") String newResource
    );
    @Modifying
    @Query("""
    UPDATE PermissionEntity p
    SET p.name = REPLACE(p.name, :oldResource, :newResource)
    WHERE p.resource = :oldResource
""")
    int updateResourceName(
            @Param("oldResource") String oldResource,
            @Param("newResource") String newResource
    );
    boolean existsByNameIn(Set<String> permissions);
}
