package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.data.querydsl.QPageRequest;

import java.util.*;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PageTest {

    private static final Collection<Integer> ALL_ITENS = IntStream.rangeClosed(1, 101).boxed().toList();
    private static final Collection<String> SORTS = List.of("some-filed:asc");
    private static final Map<String, Object> PARAMETERS = new HashMap<>();

    private static <T> void assertPage(Page<T> page, Collection<T> expectedContent, int expectedContentSize, int expectedNumber, int expectedSize, long expectedTotalElements, int expectedTotalPages, Collection<String> expectedSorts, Map<String, Object> expectedParameters, boolean expectedEmpty, boolean expectedHasContent, boolean expectedFirst, boolean expectedHasPrevious, boolean expectedLast, boolean expectedHasNext) {
        assertAll(
                () -> assertEquals(expectedContent, page.getContent(), "Page content is different from what was expected."),
                () -> assertEquals(expectedContentSize, page.getContentSize(), "Page content size is different from what was expected."),
                () -> assertEquals(expectedNumber, page.getNumber(), "Page number is different from what was expected."),
                () -> assertEquals(expectedSize, page.getSize(), "Page size is different from what was expected."),
                () -> assertEquals(expectedTotalElements, page.getTotalElements(), "Page total of elements is different from what was expected."),
                () -> assertEquals(expectedTotalPages, page.getTotalPages(), "Page total pages is different from what was expected."),
                () -> assertEquals(expectedSorts, page.getSorts(), "Page sorts is different from what was expected."),
                () -> assertEquals(expectedParameters, page.getParameters(), "Page parameters is different from what was expected."),
                () -> assertEquals(expectedEmpty, page.isEmpty(), "Page isEmpty is different from what was expected."),
                () -> assertEquals(expectedHasContent, page.isHasContent(), "Page hasContent is different from what was expected."),
                () -> assertEquals(expectedFirst, page.isFirst(), "Page isFirst is different from what was expected."),
                () -> assertEquals(expectedHasPrevious, page.isHasPrevious(), "Page hasPrevious is different from what was expected."),
                () -> assertEquals(expectedLast, page.isLast(), "Page isLast is different from what was expected."),
                () -> assertEquals(expectedHasNext, page.isHasNext(), "Page hasNext is different from what was expected.")
        );
    }

    @Nested
    class WhenUseOnWithFullInformation {

        @Test
        void verifyNoContent() {
            final Collection<Integer> content = Collections.emptyList();
            final var page = Page.of(content, 0, 1, 10, SORTS, PARAMETERS);

            assertPage(page, content, 0, 1, 10, 0L, 0, SORTS, new HashMap<>(), true, false, true, false, true, false);
        }

        @Test
        void verifyOnlyOnePage() {
            final Collection<Integer> content = ALL_ITENS;
            final var page = Page.of(content, content.size(), 1, content.size(), SORTS, PARAMETERS);

            assertPage(page, content, content.size(), 1, content.size(), content.size(), 1, SORTS, PARAMETERS, false, true, true, false, true, false);
        }


        @Test
        void verifyManyPagesButInTheFirst() {
            final Collection<Integer> content = List.of(1, 2, 3);
            final var page = Page.of(content, ALL_ITENS.size(), 1, 3, SORTS, PARAMETERS);

            assertPage(page, content, content.size(), 1, 3, ALL_ITENS.size(), 34, SORTS, new HashMap<>(), false, true, true, false, false, true);
        }

        @Test
        void verifyManyPagesButInTheMiddle() {
            final Collection<Integer> content = List.of(49, 50, 51);
            final var page = Page.of(content, ALL_ITENS.size(), 17, 3, SORTS, PARAMETERS);

            assertPage(page, content, content.size(), 17, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, false, true);
        }

        @Test
        void verifyManyPagesButInTheLast() {
            final Collection<Integer> content = List.of(100, 101);
            final var page = Page.of(content, ALL_ITENS.size(), 34, 3, SORTS, PARAMETERS);

            assertPage(page, content, content.size(), 34, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, true, false);
        }
    }

    @Nested
    class WhenUseOnWithPageable {

        @Test
        void verifyNoContent() {
            final Collection<Integer> content = Collections.emptyList();
            final var page = Page.of(content, 0, QPageRequest.of(0, 3), SORTS);

            assertPage(page, content, 0, 1, 3, 0L, 0, SORTS, new HashMap<>(), true, false, true, false, true, false);
        }

        @Test
        void verifyOnlyOnePage() {
            final Collection<Integer> content = ALL_ITENS;
            final var page = Page.of(content, content.size(), QPageRequest.of(0, content.size()), SORTS);

            assertPage(page, content, content.size(), 1, content.size(), content.size(), 1, SORTS, PARAMETERS, false, true, true, false, true, false);
        }


        @Test
        void verifyManyPagesButInTheFirst() {
            final Collection<Integer> content = List.of(1, 2, 3);
            final var page = Page.of(content, ALL_ITENS.size(), QPageRequest.of(0, 3), SORTS);

            assertPage(page, content, content.size(), 1, 3, ALL_ITENS.size(), 34, SORTS, new HashMap<>(), false, true, true, false, false, true);
        }

        @Test
        void verifyManyPagesButInTheMiddle() {
            final Collection<Integer> content = List.of(49, 50, 51);
            final var page = Page.of(content, ALL_ITENS.size(), QPageRequest.of(16, 3), SORTS);

            assertPage(page, content, content.size(), 17, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, false, true);
        }

        @Test
        void verifyManyPagesButInTheLast() {
            final Collection<Integer> content = List.of(100, 101);
            final var page = Page.of(content, ALL_ITENS.size(), QPageRequest.of(33, 3), SORTS);

            assertPage(page, content, content.size(), 34, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, true, false);
        }
    }

    @Nested
    class WhenUseOnWithSimpleCollection {

        @Test
        void verifyNoContent() {
            final Collection<Integer> content = Collections.emptyList();
            final var page = Page.of(content, 1, 3, SORTS);

            assertPage(page, content, 0, 1, 3, 0L, 0, SORTS, new HashMap<>(), true, false, true, false, true, false);
        }

        @Test
        void verifyOnlyOnePage() {
            final Collection<Integer> content = ALL_ITENS;
            final var page = Page.of(ALL_ITENS, 1, content.size(), SORTS);

            assertPage(page, content, content.size(), 1, content.size(), content.size(), 1, SORTS, PARAMETERS, false, true, true, false, true, false);
        }

        @Test
        void verifyManyPagesButInTheFirst() {
            final Collection<Integer> content = List.of(1, 2, 3);
            final var page = Page.of(ALL_ITENS, 1, 3, SORTS);

            assertPage(page, content, content.size(), 1, 3, ALL_ITENS.size(), 34, SORTS, new HashMap<>(), false, true, true, false, false, true);
        }

        @Test
        void verifyManyPagesButInTheMiddle() {
            final Collection<Integer> content = List.of(49, 50, 51);
            final var page = Page.of(ALL_ITENS, 17, 3, SORTS);

            assertPage(page, content, content.size(), 17, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, false, true);
        }

        @Test
        void verifyManyPagesButInTheLast() {
            final Collection<Integer> content = List.of(100, 101);
            final var page = Page.of(ALL_ITENS, 34, 3, SORTS);

            assertPage(page, content, content.size(), 34, 3, ALL_ITENS.size(), 34, SORTS, PARAMETERS, false, true, false, true, true, false);
        }
    }
}