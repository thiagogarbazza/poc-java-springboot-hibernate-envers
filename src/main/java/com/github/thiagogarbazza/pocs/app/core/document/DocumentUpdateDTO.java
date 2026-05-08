package com.github.thiagogarbazza.pocs.app.core.document;

import lombok.Builder;
import lombok.Getter;
import lombok.Singular;

import java.util.Collection;

@Getter
@Builder
public class DocumentUpdateDTO {

    private final String title;
    private final String sumary;
    private final String content;
    @Singular
    private final Collection<String> tags;
}
