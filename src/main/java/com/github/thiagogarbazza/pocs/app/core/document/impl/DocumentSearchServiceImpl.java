package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchFilterDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchResultDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchService;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
 class DocumentSearchServiceImpl implements DocumentSearchService {

    private final DocumentRepository documentRepository;

    @Override
    public Page<DocumentSearchResultDTO> search(final DocumentSearchFilterDTO documentSearchFilterDTO) {
        return documentRepository.search(documentSearchFilterDTO);
    }
}
