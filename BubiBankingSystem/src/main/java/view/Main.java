package view;

import controller.LoginController;
import javafx.application.Application;
import javafx.stage.Stage;
import model.BankSystem;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        BankSystem bank = new BankSystem();
        LoginController controller = new LoginController(bank);
        LoginView view = new LoginView(controller);
        view.start(stage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}

