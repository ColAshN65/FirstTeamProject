package controller;

import shared.entites.abstractions.Entity;
import shared.entites.abstractions.EntityCollection;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Level;
import shared.logging.abstractions.Logger;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import controller.abstractions.EntityRowReader;

public class FileReader<T extends Entity> {
    private final EntityRowReader<T> rowReader;
    private final EntityCollectionFactory factory;
    private final Logger logger;

    public FileReader(EntityRowReader<T> rowReader, EntityCollectionFactory factory, Logger logger) {
        this.rowReader = rowReader;
        this.factory = factory;
        this.logger = logger;
    }

    public EntityCollection read(String path) {
        logger.log(Level.INFO, String.format("Начало чтения файла: %s", path));
        List<Entity> entities = new ArrayList<>();

        try {
            Path filePath = Path.of(path);
            if (!Files.exists(filePath)) {
                logger.log(Level.WARNING, String.format("Файл не найден: %s", path));
                return factory.createEntityCollection(entities);
            }

            String content = Files.readString(filePath, StandardCharsets.UTF_8);
            
            JSONParser parser = new JSONParser();
            JSONArray array = (JSONArray) parser.parse(content);
            
            for (Object obj : array) {
                try {
                    JSONObject json = (JSONObject) obj;
                    String type = (String) json.get("type");
                    
                    if (!rowReader.getType().equals(type)) { continue; }

                    String row = json.toJSONString(); 
                    T entity = rowReader.readRow(row);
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

        return new factory.createEntityCollection(entities);
    }
}