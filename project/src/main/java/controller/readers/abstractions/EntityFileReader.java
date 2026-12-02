package controller.readers.abstractions;

import java.nio.file.Path;

public interface EntityFileReader extends EntityReader {

    public void setFilePath(Path path);
}
