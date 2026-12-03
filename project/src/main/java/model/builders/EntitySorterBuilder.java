package model.builders;

import model.abstractions.EntitySorter;
import model.abstractions.SorterBuilder;
import model.sorters.BubbleEntitySorter;
import model.sorters.EvenOnlyBubbleEntitySorter;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Logger;

import java.util.Comparator;

public class EntitySorterBuilder implements SorterBuilder {

    private final Logger logger;
    private final Comparator<Entity> comparator;
    private final EntityCollectionFactory factory;
    private boolean alternativeMode;

    public EntitySorterBuilder(Logger logger, Comparator<Entity> comparator, EntityCollectionFactory factory) {
        this.logger = logger;
        this.alternativeMode = false;
        this.comparator = comparator;
        this.factory = factory;
    }

    @Override
    public SorterBuilder setDefaultSorting() {
        this.alternativeMode = false;
        return this;
    }

    @Override
    public SorterBuilder setAlternativeSorting() {
        this.alternativeMode = true;
        return this;
    }

    @Override
    public EntitySorter build() {
        if (alternativeMode) {
            return new EvenOnlyBubbleEntitySorter(comparator, factory, logger);
        }
        return new BubbleEntitySorter(comparator, factory, logger);
    }
}
