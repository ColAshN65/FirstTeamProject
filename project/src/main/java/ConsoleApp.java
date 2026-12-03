import java.nio.file.Path;

import builds.console.ConsoleBuild;
import shared.logging.FileLogger;

public class ConsoleApp {
    public static void main(String[] args) {

        FileLogger fileLogger = new FileLogger(Path.of("log", "app.log"));

        var controller = ConsoleBuild.createController(fileLogger);
        controller.run();

        fileLogger.close();
    }
}