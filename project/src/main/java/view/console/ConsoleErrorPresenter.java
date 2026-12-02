package view.console;

import view.abstractions.ErrorPresenter;

public class ConsoleErrorPresenter implements ErrorPresenter {

    public void sendError(String header, String body){

        System.out.println("%s, %s".formatted(header, body));
    }
}
