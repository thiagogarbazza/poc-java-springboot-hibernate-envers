package com.github.thiagogarbazza.pocs.app.core.author.impl;

import com.github.thiagogarbazza.pocs.app.core.author.Author;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
@RequiredArgsConstructor
public class Author4TestService {

    private final AuthorRepository authorRepository;

    public void create(final Author author) {
        authorRepository.save(author);
    }

    public Collection<Author> all() {
        return authorRepository.findAll();
    }
}