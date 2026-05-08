package com.github.thiagogarbazza.pocs.app.core.document;

import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

import java.util.Collection;
import java.util.UUID;

@Getter
@Builder
public class DocumentCreateDTO {

    private final UUID authorId;
    private final String code;
    private final String title;
    private final String sumary;
    private final String content;
    @Singular
    private final Collection<String> tags;
    @Singular
    private final Collection<AttachmentDTO> attachments;

    @Getter
    @Builder
    public static class AttachmentDTO {

        private final String name;
        private final String contentFake;
    }
}
