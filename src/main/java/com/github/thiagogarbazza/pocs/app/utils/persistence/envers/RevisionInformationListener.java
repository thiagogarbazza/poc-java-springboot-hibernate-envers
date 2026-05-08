package com.github.thiagogarbazza.pocs.app.utils.persistence.envers;

import org.hibernate.envers.RevisionListener;

import java.time.LocalDateTime;

class RevisionInformationListener implements RevisionListener {

    @Override
    public void newRevision(final Object revisionEntity) {
        if (revisionEntity instanceof RevisionInformation revisionInformation) {
            revisionInformation.setUserName("thiagogarbazza");
            revisionInformation.setCreatedAt(LocalDateTime.now());
        }
    }
}