package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

import java.util.Collection;
import java.util.Optional;

@Getter
@SuperBuilder
public abstract class AbstractFilter {

    private static final int DEFAULT_PS = 10;

    private final Integer pn;
    private final Integer ps;
    /**
     * URL example: /api/tutorials?sort=published:desc&sort=title:asc
     * sort by [field:descending]
     * descending: asc or desc;
     */
    private final Collection<String> sort;

    public final int getPn() {
        return Optional.ofNullable(pn)
                .filter(i -> i > 0)
                .orElse(0);
    }

    public final int getPs() {
        return Optional.ofNullable(ps)
                .filter(i -> i > 0)
                .orElse(defaultPS());
    }

    protected int defaultPS() {
        return DEFAULT_PS;
    }
}
