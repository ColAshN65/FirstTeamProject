package controller.readers.console;

import java.util.Scanner;

import controller.builders.UserBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class ConsoleUserReader implements EntityReader{

    private final UserBuilder builder;
    private final Scanner scanner;

    public ConsoleUserReader(UserBuilder builder, Scanner scanner) {
        this.builder = builder;
        this.scanner = scanner;
    }

    @Override
    public Entity readEntity(){
        
        System.err.println("Введите имя:");
        builder.setName(scanner.next());

        System.err.println("Введите почту:");
        builder.setEmail(scanner.next());

        System.err.println("Введите пароль:");
        builder.setPassword(scanner.next());

        System.err.println("Введите возраст:");
        builder.setAge(scanner.nextInt());

        return builder.build();
    }
}
