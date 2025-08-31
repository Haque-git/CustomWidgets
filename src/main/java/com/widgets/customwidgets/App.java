package com.widgets.customwidgets;

import javafx.application.Application;
import javafx.stage.Stage;

import java.time.LocalDateTime;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        AssignmentWidget.open("History Essay", LocalDateTime.now(), LocalDateTime.now().plusSeconds(60));

        stage.hide();
    }

    public static void main(String[] args) {
        launch();
    }
}
