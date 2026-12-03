//АВТОР: Вятчанин Дмитрий

package controller.readers.file;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import controller.builders.BusBuilder;
import controller.readers.abstractions.EntityRowReader;
import shared.entites.abstractions.Entity;

public class BusReader implements EntityRowReader {
    private final JSONParser parser = new JSONParser();
    private final BusBuilder builder;

    public BusReader(BusBuilder builder) {
        this.builder = builder;
    }

    @Override
    public Entity readRow(String row) {
        try {
            JSONObject json = (JSONObject) parser.parse(row);

            int number = ((Number) json.get("number")).intValue();
            String model = (String) json.get("model");
            int mileage = ((Number) json.get("mileage")).intValue();

            if (number <= 0) throw new IllegalArgumentException("Номер должен быть > 0");
            if (model == null || model.isBlank()) throw new IllegalArgumentException("Модель пустая");
            if (mileage < 0) throw new IllegalArgumentException("Пробег < 0");

            return builder.setNumber(number)
                    .setModel(model)
                    .setMileAge(mileage)
                    .build();
        } catch (ParseException | NullPointerException | ClassCastException e) {
            throw new IllegalArgumentException("Ошибка парсинга Bus: " + e.getMessage(), e);
        }
    }
}