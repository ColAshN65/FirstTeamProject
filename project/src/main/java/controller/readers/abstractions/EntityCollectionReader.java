package controller.readers.abstractions;

import shared.entites.abstractions.EntityCollection;

public interface EntityCollectionReader {

    public EntityCollection readEntities() throws Exception;
}
