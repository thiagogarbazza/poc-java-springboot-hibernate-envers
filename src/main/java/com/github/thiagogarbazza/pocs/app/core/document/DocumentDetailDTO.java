package com.github.thiagogarbazza.pocs.app.core.document;

import com.github.thiagogarbazza.pocs.app.utils.persistence.envers.RevisionDTO;
import lombok.Builder;
import lombok.Getter;
import lombok.Singular;
import lombok.ToString;

import java.util.Collection;
import java.util.UUID;

@Getter
@Builder
@ToString
public class DocumentDetailDTO {

    private final UUID id;
    private final String author;
    private final String code;
    private final String title;
    private final String sumary;
    private final String content;
    @Singular
    private final Collection<AttachmentDTO> attachments;
    @Singular
    private final Collection<String> tags;
    @Singular
    private final Collection<RevisionDTO> revisions;

    @Getter
    @Builder
    public static class AttachmentDTO {

        private final UUID id;
        private final String name;
    }
}
