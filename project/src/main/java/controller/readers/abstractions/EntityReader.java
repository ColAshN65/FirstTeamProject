package controller.readers.abstractions;

import shared.entites.abstractions.Entity;

public interface EntityReader {

    public Entity readEntity() throws Exception;
}