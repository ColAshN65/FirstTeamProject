package controller.readers.abstractions;

import java.util.Optional;

import shared.entites.abstractions.EntityCollection;

public interface EntityReader {

    public Optional<EntityCollection> readEntities();
}
