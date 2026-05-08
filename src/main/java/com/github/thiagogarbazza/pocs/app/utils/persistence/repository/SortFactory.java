package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import com.querydsl.core.types.OrderSpecifier;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;

import static java.text.MessageFormat.format;
import static org.apache.commons.collections4.CollectionUtils.emptyIfNull;

@UtilityClass
public class SortFactory {

    public static Collection<OrderSpecifier<? extends Comparable<?>>> create(final Collection<String> sort, final Map<String, ComparableExpressionBase<? extends Comparable<?>>> sortOptions) {
        return emptyIfNull(sort).stream()
                .filter(StringUtils::isNotBlank)
                .map(s -> s.split(":"))
                .map(s -> createOrderSpecifier(ArrayUtils.get(s, 0), ArrayUtils.get(s, 1), sortOptions))
                .collect(Collectors.toList());
    }

    private static OrderSpecifier<? extends Comparable<?>> createOrderSpecifier(final String field, final String descending, final Map<String, ComparableExpressionBase<? extends Comparable<?>>> sortOptions) {
        if (!sortOptions.containsKey(field)) {
            throw new IllegalArgumentException(format("It is not possible to sort by {0}.", field));
        }

        final ComparableExpressionBase<? extends Comparable<?>> comparable = sortOptions.get(field);

        return "desc".equalsIgnoreCase(descending)
                ? comparable.desc()
                : comparable.asc();
    }
}
