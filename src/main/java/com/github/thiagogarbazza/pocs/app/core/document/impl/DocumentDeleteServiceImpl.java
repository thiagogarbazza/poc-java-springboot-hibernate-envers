package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.DocumentDeleteService;
import com.github.thiagogarbazza.pocs.app.utils.NotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
class DocumentDeleteServiceImpl implements DocumentDeleteService {

    private final DocumentRepository documentRepository;

    @Override
    public void delete(final UUID id) {
        if (!documentRepository.existsById(id)) {;
            throw new NotFoundException("Resource not found.");
        }

        documentRepository.deleteById(id);
    }
}
