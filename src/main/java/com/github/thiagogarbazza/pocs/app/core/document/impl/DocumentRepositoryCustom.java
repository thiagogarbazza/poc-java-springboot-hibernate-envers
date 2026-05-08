package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchFilterDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchResultDTO;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.Page;

interface DocumentRepositoryCustom {

    Page<DocumentSearchResultDTO> search(final DocumentSearchFilterDTO documentSearchFilterDTO);
}
