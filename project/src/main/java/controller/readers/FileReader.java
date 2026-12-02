//АВТОР: Вятчанин Дмитрий

package controller.readers;

import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;
import view.abstractions.ErrorPresenter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import controller.readers.abstractions.EntityFileReader;
import controller.readers.abstractions.EntityRowReader;

public class FileReader implements EntityFileReader{
    private final HashMap<String, EntityRowReader> readers;
    private final EntityCollectionFactory factory;
    private final ErrorPresenter errorPresenter;
    private final Logger logger;

    private Path currentPath; 

    public FileReader(HashMap<String, EntityRowReader> readers, EntityCollectionFactory factory, ErrorPresenter errorPresenter, Logger logger) {
        this.readers = readers;
        this.factory = factory;
        this.errorPresenter = errorPresenter;
        this.logger = logger;
    }

    public void setFilePath(Path path){
        if (!Files.exists(path)) {
            notifyWarning("Файл не найден по указанному пути: %s".formatted(path));

            return;
        }

        currentPath = path;
    }
    
    public Optional<EntityCollection> readEntities() {

        if (currentPath == null){
            notifyWarning("Путь к файлу для чтения не указан");

            return Optional.empty();
        }


        logger.log(Level.INFO, String.format("Начало чтения файла: %s", currentPath));
        List<Entity> entities = new ArrayList<>();

        try {
            String content = Files.readString(currentPath, StandardCharsets.UTF_8);
            
            JSONParser parser = new JSONParser();
            JSONArray array = (JSONArray) parser.parse(content);
            
            for (Object obj : array) {
                try {
                    JSONObject json = (JSONObject) obj;
                    String type = (String) json.get("type");

                    if (!readers.containsKey(type)){
                        logger.log(Level.WARNING, "Не найден обработчик для типа \"%s\"");
                        continue;
                    }

                    String row = json.toJSONString(); 
                    Entity entity = readers.get(type).readRow(row);
                    if (entity != null) {
                        entities.add(entity);
                    }
                } catch (Exception e) {
                    logger.log(Level.WARNING, String.format("Пропущена запись (ошибка парсинга): %s", e.getMessage()));
                }
            }
            
            logger.log(Level.INFO, String.format("Успешно прочитано сущностей: %d", entities.size()));
        } catch (IOException | ParseException  e) {
            logger.log(Level.FATAL, String.format("Ошибка чтения файла (%s): %s", currentPath, e.getMessage()));
        }

        return Optional.of(factory.createEntityCollection(entities));
    }

    private void notifyWarning(String message){ 
        logger.log(Level.WARNING, message);
        errorPresenter.sendError("Ошибка", message);
    }
}