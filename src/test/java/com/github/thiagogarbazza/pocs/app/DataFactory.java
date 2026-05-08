package com.github.thiagogarbazza.pocs.app;

import net.datafaker.Faker;
import org.apache.commons.lang3.StringUtils;

import java.util.Collection;
import java.util.Locale;

import static java.util.stream.Collectors.toSet;
import static java.util.stream.IntStream.rangeClosed;

public class DataFactory {

    private static final Faker faker = new Faker(new Locale("pt", "BR"));

    public static String createTitle(final int max) {
        final var text = faker.lorem().sentence(500);

        return StringUtils.substring(text, 0, max);
    }

    public static String createName(final int max) {
        final var text = faker.name().fullName();

        return StringUtils.substring(text, 0, max);
    }

    public static String createText(final int max) {
        final var text = String.join("\n", faker.lorem().paragraphs(50));

        return StringUtils.abbreviate(text, max);
    }

    public static Collection<String> createTags(int n) {
        return rangeClosed(0, 3)
                .mapToObj(i -> faker.word().verb().toLowerCase())
                .collect(toSet());
    }
}
