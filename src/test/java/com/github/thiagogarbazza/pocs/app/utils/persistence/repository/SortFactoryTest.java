package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import com.google.common.collect.ImmutableMap;
import com.querydsl.core.types.dsl.ComparableExpressionBase;
import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static com.github.thiagogarbazza.pocs.app.utils.persistence.repository.QExampleOfEntity4T.exampleOfEntity4T;
import static java.util.Collections.emptyList;
import static org.junit.jupiter.api.Assertions.*;

class SortFactoryTest {

    private static final Map<String, ComparableExpressionBase<? extends Comparable<?>>> SORT_OPTIONS = ImmutableMap.<String, ComparableExpressionBase<? extends Comparable<?>>>builder()
            .put("some-filed", exampleOfEntity4T.someString)
            .build();

    @Test
    void verifyWhenSortsIsEmpty() {
        assertAll(
                () -> assertEquals(emptyList(), SortFactory.create(emptyList(), SORT_OPTIONS)),
                () -> assertEquals(emptyList(), SortFactory.create(List.of(StringUtils.EMPTY), SORT_OPTIONS)),
                () -> assertEquals(emptyList(), SortFactory.create(List.of(StringUtils.SPACE), SORT_OPTIONS))
        );
    }

    @Test
    void verifyWhenSortsFiledNotExist() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> SortFactory.create(List.of("another-filed:asc"), SORT_OPTIONS));

        assertEquals(e.getMessage(), "It is not possible to sort by another-filed.");
    }

    @Test
    void verifyWhenSortsFiledExist() {
        assertAll(
                () -> assertEquals(List.of(exampleOfEntity4T.someString.asc()), SortFactory.create(List.of("some-filed:asc"), SORT_OPTIONS)),
                () -> assertEquals(List.of(exampleOfEntity4T.someString.desc()), SortFactory.create(List.of("some-filed:desc"), SORT_OPTIONS))
        );
    }

    @Test
    void verifyWhenSortsFiledExistButDescendingIsNotInformaed() {
        assertEquals(List.of(exampleOfEntity4T.someString.asc()), SortFactory.create(List.of("some-filed"), SORT_OPTIONS));
    }
}
