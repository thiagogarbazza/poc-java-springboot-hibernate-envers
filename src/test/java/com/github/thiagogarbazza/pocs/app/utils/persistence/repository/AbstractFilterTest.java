package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AbstractFilterTest {

    @Test
    void verifyGetPn() {
        Assertions.assertAll(
                () -> assertEquals(0, ExampleOfFilter4T.builder().build().getPn()),
                () -> assertEquals(0, ExampleOfFilter4T.builder().pn(0).build().getPn()),
                () -> assertEquals(0, ExampleOfFilter4T.builder().pn(-1).build().getPn()),
                () -> assertEquals(15, ExampleOfFilter4T.builder().pn(15).build().getPn())
        );
    }

    @Test
    void verifyGetPs() {
        Assertions.assertAll(
                () -> assertEquals(10, ExampleOfFilter4T.builder().build().getPs()),
                () -> assertEquals(10, ExampleOfFilter4T.builder().ps(0).build().getPs()),
                () -> assertEquals(10, ExampleOfFilter4T.builder().ps(-1).build().getPs()),
                () -> assertEquals(15, ExampleOfFilter4T.builder().ps(15).build().getPs())
        );
    }
}