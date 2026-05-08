package com.github.thiagogarbazza.pocs.app;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.thiagogarbazza.pocs.app.core.author.Author;
import com.github.thiagogarbazza.pocs.app.core.author.impl.Author4TestService;
import com.github.thiagogarbazza.pocs.app.core.document.*;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.UUID;

import static java.util.stream.Collectors.toUnmodifiableSet;
import static java.util.stream.IntStream.rangeClosed;

@Service
@RequiredArgsConstructor
public class SimulatorRunner implements CommandLineRunner {

    private final Author4TestService author4TestService;
    private final DocumentCreateService documentCreateService;
    private final DocumentUpdateService documentUpdateService;
    private final DocumentDeleteService documentDeleteService;
    private final DocumentDetailService documentDetailService;
    private final DocumentSearchService documentSearchService;

    @Override
    public void run(final String[] args) throws JsonProcessingException {
        final var objectMapper = new ObjectMapper()
                .enable(SerializationFeature.INDENT_OUTPUT)
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .disable(SerializationFeature.WRITE_DATE_KEYS_AS_TIMESTAMPS)
                .disable(SerializationFeature.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS)
                .registerModule(new JavaTimeModule());

        final Collection<Author> authors = author4TestService.all();
        final var ids = rangeClosed(1, 10).mapToObj(i -> createDocument(i, authors)).collect(toUnmodifiableSet());

        ids.forEach(id -> {
            rangeClosed(1, 2).forEachOrdered(i -> updateDocument(id));
        });


        final var document = documentDetailService.detail(ids.stream().findFirst().get());
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("Document detail: " + objectMapper.writeValueAsString(document));

        documentDeleteService.delete(document.getId());

        final var itens = documentSearchService.search(DocumentSearchFilterDTO.builder()
                .text("et")
                .ps(2)
                .sort(Collections.singleton("title:desc"))
                .build());
        System.out.println("-----------------------------------------------------------------------------------------");
        System.out.println("Document search result: " + objectMapper.writeValueAsString(itens));
    }

    private void updateDocument(final UUID id) {
        final var documentUpdateDTO = DocumentUpdateDTO.builder()
                .title(DataFactory.createTitle(100))
                .sumary(DataFactory.createTitle(500))
                .content(DataFactory.createText(500))
                .tags(DataFactory.createTags(2))
                .build();

        documentUpdateService.update(id, documentUpdateDTO);
    }

    private UUID createDocument(int count, final Collection<Author> authors) {
        final var documentCreateDTO = DocumentCreateDTO.builder()
                .code("TEST-" + StringUtils.leftPad("" + count, 4, "0"))
                .title(DataFactory.createTitle(100))
                .sumary(DataFactory.createTitle(500))
                .content(DataFactory.createText(500))
                .tags(DataFactory.createTags(3))
                .authorId(authors.stream().findAny().get().getId())
                .attachments(rangeClosed(1, 10).mapToObj(this::createDocumentAttachments).collect(toUnmodifiableSet()))
                .build();

        return documentCreateService.create(documentCreateDTO);
    }

    private DocumentCreateDTO.AttachmentDTO createDocumentAttachments(int count) {
        return DocumentCreateDTO.AttachmentDTO.builder()
                .name("Attachment " + count)
                .contentFake("Fake content " + count)
                .build();
    }
}
