package controller.console;

import java.nio.file.Path;
import java.util.Scanner;

import controller.readers.abstractions.EntityFileReader;
import controller.readers.abstractions.EntityCollectionGenerator;
import controller.readers.abstractions.EntityCollectionReader;
import shared.entites.abstractions.EntityCollection;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;
import view.abstractions.CollectionPresenter;
import view.abstractions.ErrorPresenter;

public class ConsoleReader implements EntityCollectionReader{

    private final EntityCollectionReader inputReader;
    private final EntityCollectionGenerator randomReader;
    private final EntityFileReader fileReader;
    private final Logger logger;
    private final Scanner scanner;
    private final ErrorPresenter errorPresenter;
    private final CollectionPresenter collectionPresenter;

    public ConsoleReader(
        EntityCollectionReader inputReader,
        EntityCollectionGenerator randomReader, 
        EntityFileReader fileReader,
        Logger logger,
        Scanner scanner,
        ErrorPresenter errorPresenter,
        CollectionPresenter collectionPresenter) {
        this.inputReader = inputReader;
        this.randomReader = randomReader;
        this.fileReader = fileReader;
        this.logger = logger;
        this.scanner = scanner;
        this.errorPresenter = errorPresenter;
        this.collectionPresenter = collectionPresenter;
    }

    public EntityCollection readEntities() throws Exception{

        System.out.print("Выберите способ ввода коллекции: \n1 - Из файла\n2 - Случайно\n3 - Вручную\n");

        Byte key = scanner.nextByte();

        switch (key) {
            case 1:
                //readFile() может выбросить исключение. Обработка передается выше по уровню.
                return readFile();
            
            case 2:
                //generate() может выбросить исключение. Обработка передается выше по уровню.
                var collection = randomReader.generate(50);

                System.err.println("Сгенерирована коллекция:");
                collectionPresenter.sendCollection(collection);
                return collection;

            case 3:
                //readEntities() может выбросить исключение. Обработка передается выше по уровню.
                return inputReader.readEntities();
        }

        throw new IllegalArgumentException("Введен некорректный способ ввода коллеции \"%s\"".formatted(key));
    }
    

    private EntityCollection readFile() throws Exception{

        logger.log(Level.INFO, "Пользователь выбирает чтение файла");

        while(true){
            System.out.println("Введите путь к файлу:");
            var pathRow = scanner.nextLine();

            try{
                Path path = Path.of(pathRow);
                fileReader.setFilePath(path);

                break;
            }
            catch (Exception exception){
                
                errorPresenter.sendError("Ошибка ввода", exception.getMessage());
                continue;
            }
        }

        //readEntities() может выбросить исключение. Обработка передается выше по уровню.
        var collection = fileReader.readEntities();

        System.err.println("Загружена коллекция:");
        collectionPresenter.sendCollection(collection);
        return collection;
    }
}
