package com.github.thiagogarbazza.pocs.app.utils.persistence.envers;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.hibernate.envers.AuditReaderFactory;
import org.hibernate.envers.RevisionType;
import org.hibernate.envers.query.AuditEntity;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.UUID;

@Repository
@RequiredArgsConstructor
class RevisionInformationRepository {

    private final EntityManager entityManager;

    public Collection<RevisionDTO> all(Class<?> domainClass, final UUID id) {
        final var result = AuditReaderFactory.get(entityManager).createQuery()
                .forRevisionsOfEntity(domainClass, false, true) // false = use projections instead of full entities
                .addProjection(AuditEntity.revisionNumber())
                .addProjection(AuditEntity.revisionType())
                .addProjection(AuditEntity.revisionProperty(RevisionInformation.Fields.userName))
                .addProjection(AuditEntity.revisionProperty(RevisionInformation.Fields.createdAt))
                .addProjection(AuditEntity.id())
                .add(AuditEntity.id().eq(id))
                .getResultList();

        return result.stream()
                .map(r -> {
                    var row = (Object[]) r;
                    return RevisionDTO.builder()
                            .id((Long) row[0])
                            .type(((RevisionType) row[1]).name())
                            .username(String.valueOf(row[2]))
                            .createdAt((LocalDateTime) row[3])
                            .entityID(String.valueOf(row[4]))
                            .build();
                })
                .toList();
    }
}
