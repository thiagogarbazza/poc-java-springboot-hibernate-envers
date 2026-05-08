package com.github.thiagogarbazza.pocs.app.core.document;

import java.util.UUID;

public interface DocumentCreateService {

    UUID create(DocumentCreateDTO documentCreateDTO);
}
