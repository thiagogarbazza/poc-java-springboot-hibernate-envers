package com.github.thiagogarbazza.pocs.app.core.document;

import com.github.thiagogarbazza.pocs.app.core.author.Author;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.envers.Audited;

import java.util.Collection;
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
@Table(schema = "document", name = "documents", indexes = {
        @Index(name = "idx_documents_code", columnList = "code", unique = true)
})
public class Document {

    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false, unique = true, updatable = false)
    private UUID id;
    @Column(name = "code", length = 10, nullable = false, unique = true)
    private String code;
    @Column(name = "title", length = 100)
    private String title;
    @Column(name = "sumary", length = 500)
    private String sumary;
    @Column(name = "content", length = 500)
    private String content;
    @Singular
    @ElementCollection
    @Column(name = "tag")
    @CollectionTable(schema = "document", name = "document_tags", joinColumns = {
            @JoinColumn(name = "document_id", foreignKey = @ForeignKey(name = "fk_from_document_to_document_tag"))
    })
    private Collection<String> tags;
    @Singular
    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL, orphanRemoval = true)
    private Collection<DocumentAttachment> attachments;
    @ManyToOne
    @JoinColumn(name = "author_id", foreignKey = @ForeignKey(name = "fk_from_document_to_author"))
    private Author author;
}
