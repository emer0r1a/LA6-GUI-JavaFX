package org.example.la6gui;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PasswordController {
    public TextField passwordTextField;
    public Label statusLabel;

    @FXML
    public void initialize() {
        passwordTextField.textProperty().addListener((observable, oldValue, newValue) -> {
            validatePassword(newValue);
        });
    }

    @FXML
    private void validatePassword(String password) {
        if (password.length() < 8) {
            statusLabel.setText("Password must be 8 characters long");
        } else if (password.chars().noneMatch(Character::isDigit)) {
            statusLabel.setText("Password must contain at least one digit");
        } else if (password.chars().allMatch(Character::isLetterOrDigit)) {
            statusLabel.setText("Password must contain at least one special character");
        } else {
            statusLabel.setText("Password is valid");
        }

    }
}
