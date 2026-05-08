package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.Document;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentUpdateDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentUpdateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
class DocumentUpdateServiceImpl implements DocumentUpdateService {

    private final DocumentRepository documentRepository;

    @Override
    public void update(final UUID id, final DocumentUpdateDTO documentUpdateDTO) {
        final Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource not found."));

        document.setTitle(documentUpdateDTO.getTitle());
        document.setSumary(documentUpdateDTO.getSumary());
        document.setContent(documentUpdateDTO.getContent());
        document.setTags(documentUpdateDTO.getTags());

        documentRepository.save(document);
    }
}
