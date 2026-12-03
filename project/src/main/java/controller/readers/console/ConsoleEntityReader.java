package controller.readers.console;

import java.util.HashMap;
import java.util.Scanner;

import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class ConsoleEntityReader implements EntityReader{
    
    private final HashMap<String, EntityReader> readers;
    private final Scanner scanner;
    
    public ConsoleEntityReader(HashMap<String, EntityReader> readers, Scanner scanner) {
        this.readers = readers;
        this.scanner = scanner;
    }

    public Entity readEntity() throws Exception{

        System.out.println("Выберите тип сущности:\n1 - Автобус\n2 - Машина\n3 - Пользователь");

        EntityReader currentReader;
        var key = scanner.nextByte();

        switch (key) {
            case 1:
                currentReader = readers.get("Bus");
                break;
            
            case 2:
                currentReader = readers.get("Car");
                break;

            case 3:
                currentReader = readers.get("User");
                break;

            default:
                throw new IllegalArgumentException("Введеные неправильные данные");
        }

        return currentReader.readEntity();
    }
}
