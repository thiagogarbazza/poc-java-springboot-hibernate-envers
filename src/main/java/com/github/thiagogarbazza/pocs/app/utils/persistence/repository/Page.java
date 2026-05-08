package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import static java.util.stream.Collectors.toList;

@Getter
@Builder
@RequiredArgsConstructor(access = lombok.AccessLevel.PRIVATE)
@ToString(of = {"number", "size", "sorts", "totalElements", "totalPages", "contentSize"})
public class Page<T> {


    private final Collection<T> content;
    private final int contentSize;
    private final boolean empty;
    private final boolean first;
    private final boolean hasContent;
    private final boolean hasNext;
    private final boolean hasPrevious;
    private final boolean last;
    private final int number;
    private final Map<String, Object> parameters;
    private final int size;
    private final Collection<String> sorts;
    private final long totalElements;
    private final int totalPages;

    public static <T> Page<T> of(final Collection<T> content, final long total, final int number, final int size, final Collection<String> sorts, final Map<String, Object> parameters) {
        final int totalPages = BigDecimal.valueOf(total).divide(BigDecimal.valueOf(size), RoundingMode.UP).intValue();
        final boolean hasContent = CollectionUtils.isNotEmpty(content);
        final boolean hasPrevious = number > 1;
        final boolean hasNext = number < totalPages;

        return Page.<T>builder()
                .content(content)
                .contentSize(content.size())
                .totalElements(total)
                .totalPages(totalPages)
                .number(number)
                .size(size)
                .sorts(sorts)
                .parameters(parameters)
                .hasContent(hasContent)
                .empty(!hasContent)
                .hasPrevious(hasPrevious)
                .first(!hasPrevious)
                .hasNext(hasNext)
                .last(!hasNext)
                .build();
    }

    public static <T> Page<T> of(final Collection<T> content, final long total, final Pageable pageable, final Collection<String> sorts) {
        final int number = pageable.getPageNumber() + 1; // Pageable is zero based

        return of(content, total, number, pageable.getPageSize(), sorts, new HashMap<>());
    }

    public static <T> Page<T> of(final Collection<T> items, final int number, final int size, final Collection<String> sorts) {
        final long skip = (long) (number - 1) * size;

        final Collection<T> content = items.stream()
                .skip(skip)
                .limit(size)
                .collect(toList());

        return of(content, items.size(), number, size, sorts, new HashMap<>());
    }
}
