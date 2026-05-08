package com.github.thiagogarbazza.pocs.app.utils.persistence.envers;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;
import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@FieldNameConstants
@Table(schema = "commons", name = "revisions_information")
@RevisionEntity(RevisionInformationListener.class)
class RevisionInformation {

    @Id
    @RevisionNumber
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @RevisionTimestamp
    @Column(name = "timestamp")
    private Long timestamp;
    @Column(name = "user_name")
    private String userName;
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
