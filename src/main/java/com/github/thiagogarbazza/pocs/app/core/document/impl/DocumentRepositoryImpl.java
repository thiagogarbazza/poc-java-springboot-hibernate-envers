package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.Document;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchFilterDTO;
import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchResultDTO;
import com.github.thiagogarbazza.pocs.app.core.document.QDocumentSearchResultDTO;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.AbstractRepository;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.Page;
import org.springframework.stereotype.Repository;

import static com.github.thiagogarbazza.pocs.app.core.document.QDocument.document;

@Repository
class DocumentRepositoryImpl extends AbstractRepository<Document> implements DocumentRepositoryCustom {

    protected DocumentRepositoryImpl() {
        super(Document.class);
    }

    @Override
    public Page<DocumentSearchResultDTO> search(final DocumentSearchFilterDTO documentSearchFilterDTO) {
        final var query = from(document)
                .where(DocumentSearchFilterPredicateFactory.create(documentSearchFilterDTO));
        final var projection = new QDocumentSearchResultDTO(document.id, document.code, document.title);
        final var pageable = DocumentSearchFilterPageRequestFactory.of(documentSearchFilterDTO);


        return findPage(documentSearchFilterDTO, query, pageable, projection);
    }
}
