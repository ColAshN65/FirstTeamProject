package view.console;

import shared.entites.abstractions.EntityCollection;
import view.abstractions.CollectionPresenter;

public class ConsoleCollectionPresenter implements CollectionPresenter{

    public void sendCollection(EntityCollection collection){

        for (var entity : collection.getEntites()) {
            System.out.println(entity.toString());
        }
    }
}
