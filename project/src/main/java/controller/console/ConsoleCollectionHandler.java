package controller.console;

import java.util.Scanner;

import controller.readers.abstractions.EntityReader;
import model.abstractions.EntityFinder;
import model.abstractions.SorterBuilder;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import view.abstractions.CollectionPresenter;

public class ConsoleCollectionHandler {
    private final SorterBuilder sorterBuilder;
    private final EntityFinder entityFinder;
    private final CollectionPresenter collectionPresenter;
    private final EntityReader entityReader;
    private final Scanner scanner;

    public ConsoleCollectionHandler(SorterBuilder sorterBuilder, EntityFinder entityFinder, CollectionPresenter collectionPresenter,
            EntityReader entityReader, Scanner scanner) {
        this.sorterBuilder = sorterBuilder;
        this.entityFinder = entityFinder;
        this.collectionPresenter = collectionPresenter;
        this.entityReader = entityReader;
        this.scanner = scanner;
    }

    public void handleCollection(EntityCollection collection) throws Exception{
        System.out.print("Выберите действие: \n1 - Сортировка\n2 - Альтернативная сортировка\n3 - Поиск\n");

        var key = scanner.nextByte();

        switch (key) {
            case 1:
                var sortedCollection = sorterBuilder.setDefaultSorting()
                    .build()
                    .sortEntities(collection);

                System.out.println("Отсортированная коллекция:");
                collectionPresenter.sendCollection(sortedCollection);
                break;
            
            case 2:
                var alternativeSortedCollection = sorterBuilder.setAlternativeSorting()
                    .build()
                    .sortEntities(collection);

                System.err.println("Отсортированная коллекция:");
                collectionPresenter.sendCollection(alternativeSortedCollection);
                break;

            case 3:
                Entity entity = entityReader.readEntity();

                System.err.println("Найдено совпадений: %d".formatted(
                    entityFinder.findEntity(collection, entity)
                ));
                break;

            default:
                throw new IllegalArgumentException("Введено некорректное действие \"%s\"".formatted(key));
        }
    }
}
