package com.github.thiagogarbazza.pocs.app.core.document.impl;

import com.github.thiagogarbazza.pocs.app.core.document.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface DocumentRepository extends DocumentRepositoryCustom, JpaRepository<Document, UUID> {
}


