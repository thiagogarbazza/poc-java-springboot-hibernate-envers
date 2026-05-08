package com.github.thiagogarbazza.pocs.app.core.document;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import java.util.UUID;

@Entity
@Getter
@Setter
@Audited
@Builder
@ToString
@EqualsAndHashCode
@NoArgsConstructor(access = AccessLevel.PACKAGE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Table(schema = "document", name = "documents_attachments")
public class DocumentAttachment {

    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    private UUID id;
    @Column(name = "name", length = 1000, nullable = false)
    private String name;
    @Column(name = "attachment_service_id")
    private String attachmentServiceId;
    @ManyToOne
    @JoinColumn(name = "document_id", foreignKey = @ForeignKey(name = "fk_from_document_attachment_to_document"))
    private Document document;
}
