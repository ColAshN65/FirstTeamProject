package shared.entites;

import java.util.ArrayList;
import java.util.List;

import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;

public class DefaultEntityCollection implements EntityCollection {

    private List<Entity> entites;

    public DefaultEntityCollection(List<Entity> entities){
        this.entites = entities;
    }

    public Iterable<Entity> getEntites(){
        return entites;
    }
    
    public List<Entity> getEntityList(){

        List<Entity> copy = new ArrayList<>();
        copy.addAll(entites);
        return copy;
    }
}
