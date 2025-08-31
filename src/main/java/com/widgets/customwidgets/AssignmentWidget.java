package com.widgets.customwidgets;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class AssignmentWidget {

    @FXML private Label timeLeft;
    @FXML private Label assignmentName;
    @FXML private Rectangle customProgressBar;

    private LocalDateTime deadline;
    private LocalDateTime startTime;
    private Timeline timeline;

    private double xOffset = 0;
    private double yOffset = 0;

    @FXML
    public void initialize() {
        assignmentName.setText("Untitled Assignment");
        startTime = LocalDateTime.now();
        deadline = startTime.plusDays(1);

    }


    private void animateProgress(Rectangle progressRect, LocalDateTime startTime, LocalDateTime deadline) {

        LocalDateTime now = LocalDateTime.now();
        long totalSeconds = ChronoUnit.SECONDS.between(startTime, deadline);
        long secondsLeft = Math.max(ChronoUnit.SECONDS.between(now, deadline), 0);
        double progress = 1- ((double) secondsLeft / totalSeconds);

        Stop[] stops = new Stop[] {
                new Stop(0, Color.web("#093028")),
                new Stop(progress, Color.web("#093028")),
                new Stop(progress, Color.web("#237A57")),
        };

        LinearGradient gradient = new LinearGradient(
                0, 0, 1, 0, true, CycleMethod.NO_CYCLE, stops
        );
        progressRect.setFill(gradient);

        long hours = secondsLeft / 3600;
        long minutes = (secondsLeft % 3600) / 60;
        long seconds = secondsLeft % 60;
        timeLeft.setText(String.format("%02d:%02d:%02d left", hours, minutes, seconds));

        if (secondsLeft == 0 && timeline != null) {
            timeline.stop();
        }
    }


    public void setAssignment(String name, LocalDateTime start, LocalDateTime deadline) {
        this.assignmentName.setText(name);
        this.startTime = start;
        this.deadline = deadline;

        customProgressBar.setArcWidth(customProgressBar.getHeight());
        customProgressBar.setArcHeight(customProgressBar.getHeight());
        customProgressBar.setStroke(Color.TRANSPARENT);

        animateProgress(customProgressBar, startTime, deadline);
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> animateProgress(customProgressBar, startTime, this.deadline)));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }



    public static void open(String name, LocalDateTime start, LocalDateTime deadline) {
        try {
            FXMLLoader loader = new FXMLLoader(AssignmentWidget.class.getResource("assignment-widget.fxml"));
            HBox root = loader.load();

            AssignmentWidget controller = loader.getController();
            controller.setAssignment(name, start, deadline);

            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            scene.getStylesheets().add(
                    Objects.requireNonNull(AssignmentWidget.class.getResource("assignment-widget.css")).toExternalForm()
            );

            Stage stage = new Stage(StageStyle.TRANSPARENT);
            stage.setTitle(name);
            stage.setScene(scene);


            root.setOnMousePressed(event -> {
                controller.xOffset = event.getSceneX();
                controller.yOffset = event.getSceneY();
            });
            root.setOnMouseDragged(event -> {
                stage.setX(event.getScreenX() - controller.xOffset);
                stage.setY(event.getScreenY() - controller.yOffset);
            });

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
