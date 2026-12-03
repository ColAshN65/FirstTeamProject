//АВТОР: Вятчанин Дмитрий

package controller.readers.file;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import controller.builders.CarBuilder;
import controller.readers.abstractions.EntityRowReader;
import shared.entites.abstractions.Entity;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class CarReader implements EntityRowReader {
    private final JSONParser parser = new JSONParser();
    private final CarBuilder builder;

    public CarReader(CarBuilder builder) {
        this.builder = builder;
    }

    @Override
    public Entity readRow(String row) {
        try {
            JSONObject json = (JSONObject) parser.parse(row);

            int enginePower = ((Number) json.get("enginePower")).intValue();
            String model = (String) json.get("model");
            LocalDate releaseDate = LocalDate.parse((String) json.get("releaseDate"));

            if (enginePower <= 0) throw new IllegalArgumentException("Мощность должна быть > 0");
            if (model == null || model.isBlank()) throw new IllegalArgumentException("Модель пустая");
            if (releaseDate.isAfter(LocalDate.now())) throw new IllegalArgumentException("Дата в будущем");

            return builder.setEnginePower(enginePower)
                    .setModel(model)
                    .setReleaseDate(releaseDate)
                    .build();
        } catch (ParseException | DateTimeParseException | NullPointerException | ClassCastException e) {
            throw new IllegalArgumentException("Ошибка парсинга Car: " + e.getMessage(), e);
        }
    }
}