package controller.readers.console;

import java.util.Scanner;

import controller.builders.BusBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class ConsoleBusReader implements EntityReader{

    private final BusBuilder builder;
    private final Scanner scanner;

    public ConsoleBusReader(BusBuilder builder, Scanner scanner) {
        this.builder = builder;
        this.scanner = scanner;
    }

    public Entity readEntity(){

        System.err.println("Введите номер:");
        builder.setNumber(scanner.nextInt());

        System.err.println("Введите модель:");
        builder.setModel(scanner.next());

        System.err.println("Введите пробег:");
        builder.setMileAge(scanner.nextInt());

        return builder.build();
    }
}
