package controller.readers.console;

import java.time.LocalDate;
import java.util.Scanner;

import controller.builders.CarBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class ConsoleCarReader implements EntityReader{

    private final CarBuilder builder;
    private final Scanner scanner;

    public ConsoleCarReader(CarBuilder builder, Scanner scanner) {
        this.builder = builder;
        this.scanner = scanner;
    }

    public Entity readEntity(){
        
        System.err.println("Введите мощность:");
        builder.setEnginePower(scanner.nextInt());

        System.err.println("Введите модель:");
        builder.setModel(scanner.next());

        System.err.println("Введите дату выпуска:");
        builder.setReleaseDate(LocalDate.parse(scanner.next()));

        return builder.build();
    }
}
