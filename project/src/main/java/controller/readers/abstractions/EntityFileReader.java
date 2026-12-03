package controller.readers.abstractions;

import java.nio.file.Path;

public interface EntityFileReader extends EntityCollectionReader {

    public void setFilePath(Path path) throws Exception;
}
