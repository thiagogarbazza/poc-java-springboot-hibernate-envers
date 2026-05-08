package com.github.thiagogarbazza.pocs.app.core.document;

import java.util.UUID;

public interface DocumentUpdateService {

    void update(UUID id, DocumentUpdateDTO documentUpdateDTO);
}
