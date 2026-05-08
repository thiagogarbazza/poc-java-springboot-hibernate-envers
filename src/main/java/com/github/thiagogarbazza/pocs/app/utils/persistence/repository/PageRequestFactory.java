package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import com.google.common.collect.ImmutableList;
import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import lombok.experimental.UtilityClass;
import org.springframework.data.querydsl.QPageRequest;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

import static org.apache.commons.collections4.CollectionUtils.isNotEmpty;

@UtilityClass
public class PageRequestFactory {

    public static QPageRequest of(
            final AbstractFilter abstractFilter,
            final Map<String, ComparableExpressionBase<? extends Comparable<?>>> sortOptions) {
        return of(abstractFilter, sortOptions, Collections.emptyList());
    }

    public static QPageRequest of(
            final AbstractFilter abstractFilter,
            final Map<String, ComparableExpressionBase<? extends Comparable<?>>> sortOptions,
            final Collection<OrderSpecifier<? extends Comparable<?>>> defaultSort) {
        Collection<OrderSpecifier<? extends Comparable<?>>> sorts = ImmutableList.<OrderSpecifier<? extends Comparable<?>>>builder()
                .addAll(SortFactory.create(abstractFilter.getSort(), sortOptions))
                .addAll(defaultSort)
                .build();

        if (isNotEmpty(sorts)) {
            return QPageRequest.of(abstractFilter.getPn(), abstractFilter.getPs(), sorts.toArray(new OrderSpecifier[0]));
        }

        return QPageRequest.of(abstractFilter.getPn(), abstractFilter.getPs());
    }
}
