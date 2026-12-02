package model.comparators;

import shared.entites.abstractions.Entity;

import java.util.Comparator;

public class DefaultComporator implements Comparator<Entity> {

    @Override
    public int compare(Entity first, Entity second) {
        return first.compareTo(second);
    }
}
