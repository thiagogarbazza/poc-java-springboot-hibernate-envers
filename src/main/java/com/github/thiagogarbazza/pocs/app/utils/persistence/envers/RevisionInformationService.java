package com.github.thiagogarbazza.pocs.app.utils.persistence.envers;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RevisionInformationService {

    private final RevisionInformationRepository revisionInformationRepository;

    public Collection<RevisionDTO> all(Class<?> domainClass, UUID domainID) {
        return revisionInformationRepository.all(domainClass, domainID);
    }
}
