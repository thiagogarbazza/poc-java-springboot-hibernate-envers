package com.github.thiagogarbazza.pocs.app.core.author.impl;

import com.github.thiagogarbazza.pocs.app.core.author.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

interface AuthorRepository extends AuthorRepositoryCustom, JpaRepository<Author, UUID> {
}

