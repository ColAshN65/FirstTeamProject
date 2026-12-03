import builds.console.ConsoleBuild;

public class ConsoleApp {
    public static void main(String[] args) {

        var controller = ConsoleBuild.createController();
        controller.run();
    }
}