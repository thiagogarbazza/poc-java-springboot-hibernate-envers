package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static com.github.thiagogarbazza.pocs.app.utils.persistence.repository.QExampleOfEntity4T.exampleOfEntity4T;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PredicateFactoryTest {

    @Nested
    class contains {
        @Test
        void verifyWhenValueWasNotPassed() {
            assertAll(
                    () -> assertEquals(null, PredicateFactory.contains(exampleOfEntity4T.someString, null)),
                    () -> assertEquals(null, PredicateFactory.contains(exampleOfEntity4T.someString, StringUtils.EMPTY)),
                    () -> assertEquals(null, PredicateFactory.contains(exampleOfEntity4T.someString, StringUtils.SPACE))

            );
        }

        @Test
        void verifyWhenValueWasPassed() {
            assertEquals("contains(exampleOfEntity4T.someString,some-text)", PredicateFactory.contains(exampleOfEntity4T.someString, "some-text").toString());
        }
    }

}