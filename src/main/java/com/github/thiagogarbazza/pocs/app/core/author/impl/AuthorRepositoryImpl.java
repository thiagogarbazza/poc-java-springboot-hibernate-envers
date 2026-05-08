package com.github.thiagogarbazza.pocs.app.core.author.impl;

import com.github.thiagogarbazza.pocs.app.core.author.Author;
import com.github.thiagogarbazza.pocs.app.utils.persistence.repository.AbstractRepository;
import org.springframework.stereotype.Repository;

@Repository
class AuthorRepositoryImpl extends AbstractRepository<Author> implements AuthorRepositoryCustom {

    protected AuthorRepositoryImpl() {
        super(Author.class);
    }
}
