package controller.console;

import controller.readers.abstractions.EntityCollectionReader;
import shared.entites.abstractions.EntityCollection;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;
import view.abstractions.ErrorPresenter;

public class ConsoleAppController {

    private final EntityCollectionReader reader;
    private final ConsoleCollectionHandler collectionHandler;
    private final Logger logger;
    private final ErrorPresenter errorPresenter;


    public ConsoleAppController(EntityCollectionReader reader, ConsoleCollectionHandler collectionHandler,
            Logger logger, ErrorPresenter errorPresenter) {
        this.reader = reader;
        this.collectionHandler = collectionHandler;
        this.logger = logger;
        this.errorPresenter = errorPresenter;
    }


    public void run(){

        logger.log(Level.INFO, "Запущен консольный контроллер");
        
        while (true) {

            logger.log(Level.INFO, "Начата новая сессия");
            System.out.println("#################################");
            
            //Ввод коллекции
            EntityCollection collection;
            while (true){
                try{
                    collection = reader.readEntities();
                    break;
                }
                catch (Exception exception){
                    errorPresenter.sendError("Ошибка", exception.getMessage());
                }
            }

            //Выбор действия и вывод
            while (true) {
                try{
                    collectionHandler.handleCollection(collection);
                    break;
                }
                catch(Exception exception){
                    errorPresenter.sendError("Ошибка", exception.getMessage());
                }
            }
        }
    }
}
