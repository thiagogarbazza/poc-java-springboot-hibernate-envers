package com.github.thiagogarbazza.pocs.app.utils.persistence.envers;

import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Getter
@Builder
@RequiredArgsConstructor
public class RevisionDTO {

    private final Long id;
    private final String entityID;
    private final String type;
    private final String username;
    private final LocalDateTime createdAt;
}
