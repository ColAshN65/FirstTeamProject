package model.sorters;

import model.abstractions.EntitySorter;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;

import java.util.Comparator;
import java.util.List;

public class BubbleEntitySorter extends EntitySorter {

    private final Logger logger;
    private final EntityCollectionFactory factory;

    public BubbleEntitySorter(Comparator<Entity> comparator, EntityCollectionFactory factory, Logger logger) {
        super(comparator);
        this.factory = factory;
        this.logger = logger;
    }

    @Override
    public EntityCollection sortEntities(EntityCollection entities) {

        logger.log(Level.INFO, "Начало сортировки");

        List<Entity> list = entities.getEntityList();
        int n = list.size();
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                Entity current = list.get(j);
                Entity next = list.get(j + 1);

                if (comparator.compare(current, next) > 0) {
                    list.set(j, next);
                    list.set(j + 1, current);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }

        logger.log(Level.INFO, "Конец сортировки");
        return factory.createEntityCollection(list);
    }

}
