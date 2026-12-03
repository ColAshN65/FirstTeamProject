package controller.readers.abstractions;

import shared.entites.abstractions.EntityCollection;

public interface EntityCollectionGenerator{

    public EntityCollection generate(int count) throws Exception;
}
