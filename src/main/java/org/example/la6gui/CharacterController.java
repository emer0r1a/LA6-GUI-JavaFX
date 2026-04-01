package org.example.la6gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;

public class CharacterController {
    public Label textLabel;
    public CheckBox vowelCheckbox;
    public CheckBox consonantCheckbox;
    public CheckBox numberCheckbox;
    public Button removeButton;
    public Button restoreButton;
    private StringBuilder text;
    private String defaultText = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    @FXML
    protected void setTextLabel() {
        text = new StringBuilder();
        if(!vowelCheckbox.isSelected() && !consonantCheckbox.isSelected()) {
            text.append("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        }
        else if(!consonantCheckbox.isSelected()) {
            text.append("BCDFGHJKLMNPQRSTVWXYZ");
        } else if(!vowelCheckbox.isSelected()) {
            text.append("AEIOU");
        }
        if(!numberCheckbox.isSelected()) {
            text.append("0123456789");
        }

    }

    @FXML
    protected void removeButtonClicked() {
        setTextLabel();
        textLabel.setText(text.toString());

    }

    @FXML
    protected void restoreButtonClicked() {
        textLabel.setText(defaultText);
        vowelCheckbox.setSelected(false);
        consonantCheckbox.setSelected(false);
        numberCheckbox.setSelected(false);
    }
}
