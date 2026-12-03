//АВТОР: Вятчанин Дмитрий

package controller.readers.file;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import controller.builders.UserBuilder;
import controller.readers.abstractions.EntityRowReader;
import shared.entites.abstractions.Entity;

public class UserReader implements EntityRowReader {
    private final JSONParser parser = new JSONParser();
    private final UserBuilder builder;

    public UserReader(UserBuilder builder) {
        this.builder = builder;
    }

    @Override
    public Entity readRow(String row) {
        try {
            JSONObject json = (JSONObject) parser.parse(row);

            String name = (String) json.get("name");
            String password = (String) json.get("password");
            String email = (String) json.get("email");
            int age = ((Number) json.get("age")).intValue();

            if (name == null || name.isBlank()) throw new IllegalArgumentException("Имя пустое");
            if (password == null || password.isBlank()) throw new IllegalArgumentException("Пароль пустой");
            if (email == null || !email.contains("@")) throw new IllegalArgumentException("Некорректный email");
            if (age < 18 || age > 120) throw new IllegalArgumentException("Возраст вне диапазона");

            return builder.setName(name)
                    .setPassword(password)
                    .setEmail(email)
                    .setAge(age)
                    .build();
        } catch (ParseException | NullPointerException | ClassCastException e) {
            throw new IllegalArgumentException("Ошибка парсинга User: " + e.getMessage(), e);
        }
    }
}