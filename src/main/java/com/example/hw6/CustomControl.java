package com.example.hw6;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;

public class CustomControl extends StackPane {

    private String controlName;
    private Label label;
    private ControlClickHandler handler;

    public CustomControl(String controlName) {

        this.controlName = controlName;
        label = new Label(controlName);

        setPrefSize(100,100);
        setAlignment(Pos.CENTER);

        setStyle("-fx-background-color: lightgray; -fx-border-color: white;");

        getChildren().add(label);

        setOnMouseClicked(e -> {
            if(handler != null){
                handler.onControlClicked(controlName);
            }
        });
    }

    public void setClickHandler(ControlClickHandler handler){
        this.handler = handler;
    }

    public String getControlName(){
        return controlName;
    }

    public void setSelected(boolean selected){

        if(selected){
            setStyle("-fx-background-color: red; -fx-border-color: white;");
        } else {
            setStyle("-fx-background-color: lightgray; -fx-border-color: white;");
        }
    }
}