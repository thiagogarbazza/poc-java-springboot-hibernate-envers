package com.github.thiagogarbazza.pocs.app.utils.persistence.repository;

import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.StringPath;
import lombok.experimental.UtilityClass;
import org.apache.commons.lang3.StringUtils;

@UtilityClass
public class PredicateFactory {

    public static Predicate contains(final StringPath path, final String value) {
        return StringUtils.isNotBlank(value)
                ? path.contains(value)
                : null;
    }
}
