package com.github.thiagogarbazza.pocs.app.core.document;


import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.Page;

public interface DocumentSearchService {

    Page<DocumentSearchResultDTO> search(DocumentSearchFilterDTO documentSearchFilterDTO);
}
