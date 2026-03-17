package com.example.hw6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class ClickApp extends Application implements ControlClickHandler {

    private Label message;
    private List<CustomControl> controls = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        message = new Label("No control selected");
        message.setStyle("-fx-font-size:18");

        HBox box = new HBox(10);

        for(int i=0;i<7;i++){

            CustomControl control = new CustomControl("Control " + i);
            control.setClickHandler(this);

            controls.add(control);
            box.getChildren().add(control);
        }

        VBox root = new VBox(40);
        root.setPadding(new Insets(30));

        root.getChildren().addAll(message, box);

        Scene scene = new Scene(root,800,300);

        stage.setTitle("ClickApp");
        stage.setScene(scene);
        stage.show();
    }

    @Override
    public void onControlClicked(String controlName) {

        message.setText("Selected control: " + controlName);

        for(CustomControl c : controls){

            boolean selected = c.getControlName().equals(controlName);
            c.setSelected(selected);

        }
    }

    public static void main(String[] args) {
        launch();
    }
}