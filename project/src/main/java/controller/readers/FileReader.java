//АВТОР: Вятчанин Дмитрий

package controller.readers;

import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;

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

import controller.readers.abstractions.EntityRowReader;

public class FileReader {
    private final HashMap<String, EntityRowReader> readers;
    private final EntityCollectionFactory factory;
    private final Logger logger;

    public FileReader(HashMap<String, EntityRowReader> readers, EntityCollectionFactory factory, Logger logger) {
        this.readers = readers;
        this.factory = factory;
        this.logger = logger;
    }
    
    public Optional<EntityCollection> read(String path) {
        logger.log(Level.INFO, String.format("Начало чтения файла: %s", path));
        List<Entity> entities = new ArrayList<>();

        try {
            Path filePath = Path.of(path);
            if (!Files.exists(filePath)) {
                logger.log(Level.WARNING, String.format("Файл не найден: %s", path));
                return Optional.empty();
            }

            String content = Files.readString(filePath, StandardCharsets.UTF_8);
            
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
            logger.log(Level.FATAL, String.format("Ошибка чтения файла (%s): %s", path, e.getMessage()));
        }

        return Optional.of(factory.createEntityCollection(entities));
    }
}