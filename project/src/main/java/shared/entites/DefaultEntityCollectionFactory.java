package shared.entites;

import java.util.List;

import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;

public class DefaultEntityCollectionFactory implements EntityCollectionFactory {

    public EntityCollection createEntityCollection(List<Entity> entities){

        return new DefaultEntityCollection(entities);
    }
}
