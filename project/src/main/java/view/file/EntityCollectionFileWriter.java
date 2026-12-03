package view.file;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import shared.entites.abstractions.EntityCollection;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;
import view.abstractions.CollectionPresenter;

public class EntityCollectionFileWriter implements CollectionPresenter {

	private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd.HH-mm-ss");

    public final String directoryPath;
    public final Logger logger;

    public EntityCollectionFileWriter(String directoryPath, Logger logger) {
        this.directoryPath = directoryPath;
        this.logger = logger;
    }

    public void sendCollection(EntityCollection collection){

        Path path = Path.of(directoryPath, String.format("%s-%s.txt", "Result", LocalDateTime.now().format(FMT).toString()));

        try(BufferedWriter writer = Files.newBufferedWriter(path,
        		StandardCharsets.UTF_8,
        		StandardOpenOption.CREATE,
        		StandardOpenOption.WRITE,
        		StandardOpenOption.APPEND)){

            for (var entity : collection.getEntites()) {
                writer.write(entity.toString());
                writer.newLine();
            }
        }
        catch(Exception exception){
            logger.log(Level.FATAL, "Возникло исключение при записи коллекции в файл %s:\n%s".formatted(path.toUri(), exception.getMessage()));
        }
    }
}
