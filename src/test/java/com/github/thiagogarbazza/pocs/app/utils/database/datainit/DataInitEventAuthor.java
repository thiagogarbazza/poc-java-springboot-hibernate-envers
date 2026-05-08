package com.github.thiagogarbazza.pocs.app.utils.database.datainit;

import com.github.thiagogarbazza.pocs.app.DataFactory;
import com.github.thiagogarbazza.pocs.app.core.author.Author;
import com.github.thiagogarbazza.pocs.app.core.author.impl.Author4TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import static java.util.stream.IntStream.rangeClosed;

@Component
@RequiredArgsConstructor
class DataInitEventAuthor implements DataInitEvent{

    private final Author4TestService author4TestService;

    @Override
    public void execute() {
        author4TestService.create(Author.builder()
                .name("Thiago Garbazza")
                .build());


        rangeClosed(1, 10).forEach(i -> author4TestService.create(Author.builder()
                .name(DataFactory.createName(1000))
                .build()));
    }
}
