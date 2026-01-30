package com.example.tidsrejseagenturet;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;

public class ControllerLogin {

    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;

    ///  Login metode fra Login skærm.
    /// On click -> Gyldig login -> Skift skærm.
    /// On CLick -> Ikke gyldig login -> Fejl.
    @FXML
    public void onLoginClicked (ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (username.equals("Admin") && password.equals("Password")){
            SceneNavigator.switchTo(event, "Homescreen.fxml");
        } else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Error!");
            alert.setHeaderText("Invalid Credentials");
            alert.setContentText("Username or password is incorrect. Please try again");
            alert.showAndWait();
        }
        updateHUD();
    }

    public void updateHUD() {
        usernameField.clear();
        passwordField.clear();
    }



}
