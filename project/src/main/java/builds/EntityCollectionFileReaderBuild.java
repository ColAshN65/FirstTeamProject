package builds;

import java.util.HashMap;

import controller.builders.BusBuilder;
import controller.builders.CarBuilder;
import controller.builders.UserBuilder;
import controller.readers.abstractions.EntityFileReader;
import controller.readers.abstractions.EntityRowReader;
import controller.readers.file.BusReader;
import controller.readers.file.CarReader;
import controller.readers.file.FileReader;
import controller.readers.file.UserReader;
import shared.entites.abstractions.EntityCollectionFactory;
import shared.logging.abstractions.Logger;

public class EntityCollectionFileReaderBuild {
    
    public static EntityFileReader createFileCollectionReader(BusBuilder busBuilder, CarBuilder carBuilder, UserBuilder userBuilder, EntityCollectionFactory entityCollectionFactory, Logger logger){
            
        EntityRowReader fileBusReader = new BusReader(busBuilder);
        EntityRowReader fileCarReader = new CarReader(carBuilder);
        EntityRowReader fileUserReader = new UserReader(userBuilder);

        var fileReaders = new HashMap<String, EntityRowReader>();

        fileReaders.put("Bus", fileBusReader);
        fileReaders.put("Car", fileCarReader);
        fileReaders.put("User", fileUserReader);
        
        return new FileReader(fileReaders, entityCollectionFactory, logger);
    }
}
