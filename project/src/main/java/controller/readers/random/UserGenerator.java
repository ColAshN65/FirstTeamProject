package controller.readers.random;

import java.util.List;
import java.util.Random;

import controller.builders.UserBuilder;
import controller.readers.abstractions.EntityReader;
import shared.entites.abstractions.Entity;

public class UserGenerator extends Generator implements EntityReader {


    private final List<String> namePool;
    private final List<String> emailPool;
    private final List<String> passwordPool;
    private final List<Integer> agePool;

    private final UserBuilder builder;

    public UserGenerator(
        List<String> namePool,
        List<String> emailPool,
        List<String> passwordPool,
        List<Integer> agePool,
        UserBuilder builder,
        Random random) {

        super(random);
        
        this.namePool = namePool;
        this.emailPool = emailPool;
        this.passwordPool = passwordPool;
        this.agePool = agePool;
        this.builder = builder;
    }


    public Entity readEntity() throws Exception{

        builder.setName(getRandom(namePool));
        builder.setEmail(getRandom(emailPool));
        builder.setPassword(getRandom(passwordPool));
        builder.setAge(getRandom(agePool));

        return builder.build();
    }
}
