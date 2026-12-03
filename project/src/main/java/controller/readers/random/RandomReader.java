package controller.readers.random;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import controller.readers.abstractions.EntityCollectionGenerator;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;

public class RandomReader extends Generator implements EntityCollectionGenerator{

    private final List<EntityReader> readers;
    private final EntityCollectionFactory factory;

    public RandomReader(Random random, EntityCollectionFactory factory, List<EntityReader> readers) {
        super(random);
        this.readers = readers;
        this.factory = factory;
    }

    @Override
    public EntityCollection generate(int count) throws Exception {

        var list = new ArrayList<Entity>();

        for(int i = 0; i < count; i++){
            var entity = getRandom(readers).readEntity();
            list.add(entity);
        }

        return factory.createEntityCollection(list);
    }

}
