package builds;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

import controller.builders.BusBuilder;
import controller.builders.CarBuilder;
import controller.builders.UserBuilder;
import controller.readers.abstractions.EntityCollectionGenerator;
import controller.readers.abstractions.EntityReader;
import controller.readers.random.BusGenerator;
import controller.readers.random.CarGenerator;
import controller.readers.random.RandomReader;
import controller.readers.random.UserGenerator;
import shared.entites.abstractions.EntityCollectionFactory;

public class EntityCollectionGeneratorBuild {
    public static EntityCollectionGenerator createRandomCollectionGenerator(BusBuilder busBuilder, CarBuilder carBuilder, UserBuilder userBuilder, Random random, EntityCollectionFactory entityCollectionFactory){

        //Автобус
        var numberPool = new ArrayList<Integer>();
        numberPool.add(101);
        numberPool.add(202);
        numberPool.add(303);
        numberPool.add(404);
        numberPool.add(505);

        var busModelPool = new ArrayList<String>();
        busModelPool.add("Micro");
        busModelPool.add("Bus");
        busModelPool.add("Electro");

        var mileagePool = new ArrayList<Integer>();
        mileagePool.add(100_001);
        mileagePool.add(200_002);
        mileagePool.add(300_003);
        EntityReader busGenerator = new BusGenerator(numberPool, busModelPool, mileagePool, busBuilder, random);

        //Машина
        var enginePowerPool = new ArrayList<Integer>();
        enginePowerPool.add(151);
        enginePowerPool.add(252);
        enginePowerPool.add(353);
        enginePowerPool.add(454);
        enginePowerPool.add(555);

        var carModelPool = new ArrayList<String>();
        carModelPool.add("Sedan");
        carModelPool.add("Crossover");
        carModelPool.add("Cabriolet");

        var releaseDatePool = new ArrayList<LocalDate>();
        releaseDatePool.add(LocalDate.of(1999, 01, 10));
        releaseDatePool.add(LocalDate.of(2000, 02, 20));
        releaseDatePool.add(LocalDate.of(2001, 03, 30));
        EntityReader carGenerator = new CarGenerator(enginePowerPool, carModelPool, releaseDatePool, carBuilder, random);

        //Пользовательvar enginePowerPool = new ArrayList<Integer>();
        var namePool = new ArrayList<String>();
        namePool.add("Alex");
        namePool.add("Max");
        namePool.add("Pavel");

        var enailPool = new ArrayList<String>();
        enailPool.add("mail@mail.ru");
        enailPool.add("gmail@gmail.com");
        enailPool.add("yandex@yandex.ru");

        var password = new ArrayList<String>();
        password.add("QWERTY");
        password.add("12345678");
        password.add("QWERTY12345678");

        var agePool = new ArrayList<Integer>();
        agePool.add(18);
        agePool.add(19);
        agePool.add(20);
        agePool.add(21);
        agePool.add(22);
        EntityReader userGenerator = new UserGenerator(namePool, enailPool, password, agePool, userBuilder, random);

        var entityGenerators = new ArrayList<EntityReader>();

        //entityGenerators.add(busGenerator);
        entityGenerators.add(carGenerator);
        //entityGenerators.add(userGenerator);

        return new RandomReader(random, entityCollectionFactory, entityGenerators);
    }
}
