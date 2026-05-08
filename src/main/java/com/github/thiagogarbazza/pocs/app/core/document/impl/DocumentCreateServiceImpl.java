package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.author.Author;
import com.github.thiagogarbazza.pocs.app.core.document.Document;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentAttachment;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentCreateDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentCreateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
class DocumentCreateServiceImpl implements DocumentCreateService {

    private final DocumentRepository documentRepository;

    @Override
    public UUID create(final DocumentCreateDTO documentCreateDTO) {
        final var item = Document.builder()
                .code(documentCreateDTO.getCode())
                .title(documentCreateDTO.getTitle())
                .sumary(documentCreateDTO.getSumary())
                .content(documentCreateDTO.getContent())
                .tags(documentCreateDTO.getTags())
                .attachments(documentCreateDTO.getAttachments().stream()
                        .map(attachment -> DocumentAttachment.builder()
                                .name(attachment.getName())
                                .attachmentServiceId(UUID.randomUUID().toString())
                                .build())
                        .toList())
                .author(Author.builder().id(documentCreateDTO.getAuthorId()).build())
                .build();
        item.getAttachments().forEach(attachment -> attachment.setDocument(item));

        return documentRepository.save(item).getId();
    }
}
