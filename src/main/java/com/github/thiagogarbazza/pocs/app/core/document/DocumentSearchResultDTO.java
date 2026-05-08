package com.github.thiagogarbazza.pocs.app.core.document;

import com.querydsl.core.annotations.QueryProjection;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@Builder
@ToString
public class DocumentSearchResultDTO {

    private final UUID id;
    private final String code;
    private final String title;

    @QueryProjection
    public DocumentSearchResultDTO(final UUID id, final String code, final String title) {
        this.id = id;
        this.code = code;
        this.title = title;
    }
}
