package builds.console;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Random;
import java.util.Scanner;

import builds.EntityCollectionFileReaderBuild;
import builds.EntityCollectionGeneratorBuild;
import controller.builders.BusBuilder;
import controller.builders.CarBuilder;
import controller.builders.UserBuilder;
import controller.console.ConsoleAppController;
import controller.console.ConsoleCollectionHandler;
import controller.console.ConsoleReader;
import controller.readers.abstractions.EntityCollectionGenerator;
import controller.readers.abstractions.EntityCollectionReader;
import controller.readers.abstractions.EntityFileReader;
import controller.readers.abstractions.EntityReader;
import controller.readers.console.ConsoleBusReader;
import controller.readers.console.ConsoleCarReader;
import controller.readers.console.ConsoleCollectionReader;
import controller.readers.console.ConsoleEntityReader;
import controller.readers.console.ConsoleUserReader;
import model.abstractions.EntityFinder;
import model.abstractions.SorterBuilder;
import model.builders.EntitySorterBuilder;
import model.comparators.DefaultComporator;
import model.finders.DefaultEntityFinder;
import shared.entites.DefaultEntityCollectionFactory;
import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.ConsoleLogger;
import shared.logging.abstractions.Logger;
import view.abstractions.CollectionPresenter;
import view.abstractions.ErrorPresenter;
import view.console.ConsoleCollectionPresenter;
import view.console.ConsoleErrorPresenter;

public class ConsoleBuild {
    
    public static ConsoleAppController createController(){

        Random random = new Random();

        //Shared
        Logger logger = new ConsoleLogger();
        EntityCollectionFactory entityCollectionFactory = new DefaultEntityCollectionFactory();

        //View
        ErrorPresenter errorPresenter = new ConsoleErrorPresenter();
        CollectionPresenter collectionPresenter = new ConsoleCollectionPresenter();

        //Model
        Comparator<Entity> comparator = new DefaultComporator();
        EntityFinder entityFinder = new DefaultEntityFinder(logger, 4);
        SorterBuilder entitySorterBuilder = new EntitySorterBuilder(logger, comparator, entityCollectionFactory);

        //Controller
        Scanner scanner = new Scanner(System.in);
        BusBuilder busBuilder = new BusBuilder(); //У билдеров нет потокобезопасности. Но пока инициализация коллекции синхронна, билдер может быть синглтоном.
        CarBuilder carBuilder = new CarBuilder();
        UserBuilder userBuilder = new UserBuilder(); 

        //ConsoleReader
        EntityReader consoleBusReader = new ConsoleBusReader(busBuilder, scanner);
        EntityReader consoleCarReader = new ConsoleCarReader(carBuilder, scanner);
        EntityReader consoleUserReader = new ConsoleUserReader(userBuilder, scanner);

        var consoleReaders = new HashMap<String, EntityReader>();

        consoleReaders.put("Bus", consoleBusReader);
        consoleReaders.put("Car", consoleCarReader);
        consoleReaders.put("User", consoleUserReader);

        EntityReader consoleEntityReader = new ConsoleEntityReader(consoleReaders, scanner);
        
        EntityCollectionReader consoleCollectionReader = new ConsoleCollectionReader(consoleEntityReader, entityCollectionFactory, scanner, errorPresenter);

        //FileReader
        EntityFileReader fileCollectionReader = EntityCollectionFileReaderBuild.createFileCollectionReader(busBuilder, carBuilder, userBuilder, entityCollectionFactory, logger);

        //RandomGenerator
        EntityCollectionGenerator randomCollectionReader = EntityCollectionGeneratorBuild.createRandomCollectionGenerator(busBuilder, carBuilder, userBuilder, random, entityCollectionFactory);
        

        EntityCollectionReader consoleReader = new ConsoleReader(consoleCollectionReader, randomCollectionReader, fileCollectionReader, logger, scanner, errorPresenter, collectionPresenter);
        ConsoleCollectionHandler consoleCollectionHandler = new ConsoleCollectionHandler(entitySorterBuilder, entityFinder, collectionPresenter, consoleEntityReader, scanner);
        
        return new ConsoleAppController(consoleReader, consoleCollectionHandler, logger, errorPresenter);
    }
}
