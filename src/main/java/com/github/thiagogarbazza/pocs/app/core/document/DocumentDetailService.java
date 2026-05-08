package com.github.thiagogarbazza.pocs.app.core.document;

import java.util.UUID;

public interface DocumentDetailService {

    DocumentDetailDTO detail(UUID id);
}
