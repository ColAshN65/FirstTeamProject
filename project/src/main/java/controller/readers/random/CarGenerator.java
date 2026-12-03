package controller.readers.random;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

import controller.builders.CarBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class CarGenerator extends Generator implements EntityReader {
    
    private final List<Integer> enginePowerPool;
    private final List<String> modelPool;
    private final List<LocalDate> releaseDatePool;

    private final CarBuilder builder;

    public CarGenerator(
        List<Integer> enginePowerPool,
        List<String> modelPool,
        List<LocalDate> releaseDatePool,
        CarBuilder builder,
        Random random) {

        super(random);
        
        this.enginePowerPool = enginePowerPool;
        this.modelPool = modelPool;
        this.releaseDatePool = releaseDatePool;
        this.builder = builder;
    }


    public Entity readEntity() throws Exception{

        builder.setEnginePower(getRandom(enginePowerPool));
        builder.setModel(getRandom(modelPool));
        builder.setReleaseDate(getRandom(releaseDatePool));

        return builder.build();
    }
}
