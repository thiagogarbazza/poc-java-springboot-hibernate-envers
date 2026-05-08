package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchFilterDTO;
import com.github.thiagogarbazza.pocs.app.core.document.QDocument;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import lombok.experimental.UtilityClass;

import static com.github.thiagogarbazza.pocs.app.utils.persistence.repository.PredicateFactory.contains;

@UtilityClass
class DocumentSearchFilterPredicateFactory {

    public static Predicate create(final DocumentSearchFilterDTO documentSearchFilterDTO) {
        return new BooleanBuilder()
                .and(contains(QDocument.document.title, documentSearchFilterDTO.getText()));
    }
}
