package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.DocumentSearchFilterDTO;
import com.github.thiagogarbazza.pocs.app.core.document.QDocument;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.PageRequestFactory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import lombok.experimental.UtilityClass;
import org.springframework.data.querydsl.QPageRequest;

import java.util.Collection;
import java.util.Map;

@UtilityClass
class DocumentSearchFilterPageRequestFactory {

    private static final Map<String, ComparableExpressionBase<? extends Comparable<?>>> SORT_OPTIONS = ImmutableMap.<String, ComparableExpressionBase<? extends Comparable<?>>>builder()
            .put("code", QDocument.document.code)
            .put("title", QDocument.document.title)
            .build();

    public static QPageRequest of(final DocumentSearchFilterDTO documentSearchFilterDTO) {
        return PageRequestFactory.of(documentSearchFilterDTO, SORT_OPTIONS, defaultSort());
    }

    private static Collection<OrderSpecifier<? extends Comparable<?>>> defaultSort() {
        return ImmutableList.<OrderSpecifier<? extends Comparable<?>>>builder()
                .add(QDocument.document.code.asc())
                .build();
    }
}
