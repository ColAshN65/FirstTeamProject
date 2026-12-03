package controller.readers.random;

import java.util.List;
import java.util.Random;

import controller.builders.BusBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class BusGenerator extends Generator implements EntityReader{

    private final List<Integer> numberPool;
    private final List<String> modelPool;
    private final List<Integer> milagePool;

    private final BusBuilder builder;

    public BusGenerator(
        List<Integer> numberPool,
        List<String> modelPool,
        List<Integer> milagePool,
        BusBuilder builder,
        Random random) {

        super(random);
        
        this.numberPool = numberPool;
        this.modelPool = modelPool;
        this.milagePool = milagePool;
        this.builder = builder;
    }


    public Entity readEntity() throws Exception{

        builder.setNumber(getRandom(numberPool));
        builder.setModel(getRandom(modelPool));
        builder.setMileAge(getRandom(milagePool));

        return builder.build();
    }
}
