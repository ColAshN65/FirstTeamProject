package controller.readers.random;

import java.util.List;
import java.util.Random;

public abstract class Generator {

    private final Random random;

    public Generator(Random random) {
        this.random = random;
    }

    protected <T> T getRandom(List<T> pool){

        var index = random.nextInt(0, pool.size());
        return pool.get(index);
    }
}
