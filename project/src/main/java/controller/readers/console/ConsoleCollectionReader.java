package controller.readers.console;

import java.util.ArrayList;
import java.util.Scanner;

import controller.readers.abstractions.EntityCollectionReader;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;
import view.abstractions.ErrorPresenter;

public class ConsoleCollectionReader implements EntityCollectionReader {
    private final EntityReader reader;
    private final EntityCollectionFactory factory;
    private final Scanner scanner;
    private final ErrorPresenter errorPresenter;

    public ConsoleCollectionReader(
        EntityReader reader, 
        EntityCollectionFactory factory,
        Scanner scanner,
        ErrorPresenter errorPresenter) {
        this.reader = reader;
        this.factory = factory;
        this.scanner = scanner;
        this.errorPresenter = errorPresenter;
    }


    public EntityCollection readEntities() throws Exception{

        var entities = new ArrayList<Entity>();

        System.out.println("Введите количество сущностей:");

        var count = Integer.parseInt(scanner.nextLine());

        for(int i = 0; i < count; i++){

            while (true) {
                try{
                    entities.add(reader.readEntity());
                    break;
                }
                catch(Exception exception){
                    errorPresenter.sendError("Ошибка ввода", exception.getMessage());
                }
            }
        }

        return factory.createEntityCollection(entities);
    }
}
