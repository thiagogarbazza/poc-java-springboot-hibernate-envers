package com.github.thiagogarbazza.pocs.app.core.document;

import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.AbstractFilter;
import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class DocumentSearchFilterDTO extends AbstractFilter {

    private final String text;
}
