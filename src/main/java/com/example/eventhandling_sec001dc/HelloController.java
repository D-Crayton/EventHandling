package com.example.eventhandling_sec001dc;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;


public class HelloController {
    @FXML
    private TextField nameField;
    @FXML
    private Button helloButton;
    @FXML
    private Button byeButton;
    @FXML
    private CheckBox CheckHoe;
    @FXML
    private Label OurLabel;

    @FXML
    public void initialize() { // Has to be at start of code
        helloButton.setDisable(true);
        byeButton.setDisable(true);
    }
    @FXML
    public void onButtonClicked(ActionEvent event) {

        if(event.getSource().equals(helloButton)) {
            System.out.println("Hello  "+nameField.getText());
        }
        else if(event.getSource().equals(byeButton)) {
            System.out.println("Bye "+nameField.getText());
        }
        Runnable task = new Runnable() {
            @Override
            public void run() {
                try {
                    String s = Platform.isFxApplicationThread() ? "UI Thread" : "Background Thread";
                    System.out.println("I am going to sleep on a "+s);
                    Thread.sleep(10000);
                    Platform.runLater(new Runnable() {
                        @Override
                        public void run() {
                            String s = Platform.isFxApplicationThread() ? "UI Thread" : "Background Thread";
                            System.out.println("I am updating label on the "+s);
                            OurLabel.setText("Updated Label");
                        }
                    });
                }catch (InterruptedException e2) {
                    System.out.println("Got interrupted");
                }
            }
        };
        new Thread(task).start();


        if(CheckHoe.isSelected()) {
            nameField.clear();
            helloButton.setDisable(true);
            byeButton.setDisable(true);
        }
    }

    public void handleKeyReleased(){
        String text = nameField.getText();
        boolean disabledButtons = text.isEmpty() | text.trim().isEmpty();
        helloButton.setDisable(disabledButtons);
        byeButton.setDisable(disabledButtons);
    }

    @FXML
    public void handleChange(){
        System.out.println("The checkbox is "+(CheckHoe.isSelected() ? "checked" : "unchecked"));

    }
}