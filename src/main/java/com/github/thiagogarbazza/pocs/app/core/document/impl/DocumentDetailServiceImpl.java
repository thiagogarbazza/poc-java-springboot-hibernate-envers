package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.Document;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentDetailDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentDetailService;
import com.github.thiagogarbazza.pocs.app.utils.NotFoundException;
import com.github.thiagogarbazza.pocs.app.utils.persistence.envers.RevisionDTO;
import com.github.thiagogarbazza.pocs.app.utils.persistence.envers.RevisionInformationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.history.Revisions;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collection;
import java.util.UUID;

@Service
@RequiredArgsConstructor
class DocumentDetailServiceImpl implements DocumentDetailService {

    private final DocumentRepository documentRepository;
    private final RevisionInformationService revisionInformationService;

    @Override
    @Transactional(propagation = Propagation.REQUIRED, readOnly = true)
    public DocumentDetailDTO detail(final UUID id) {
        final var document = documentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Resource not found."));

        return DocumentDetailDTO.builder()
                .id(id)
                .author(document.getAuthor().getName())
                .code(document.getCode())
                .title(document.getTitle())
                .sumary(document.getSumary())
                .content(document.getContent())
                .tags(document.getTags())
                .revisions(revisionInformationService.all(Document.class, id))
                .attachments(document.getAttachments().stream()
                        .map(attachment -> DocumentDetailDTO.AttachmentDTO.builder()
                                .id(attachment.getId())
                                .name(attachment.getName())
                                .build())
                        .toList())
                .build();
    }
}
