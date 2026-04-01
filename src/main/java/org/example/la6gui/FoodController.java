package org.example.la6gui;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class FoodController {
    public CheckBox cPizza;
    public CheckBox cBurger;
    public CheckBox cFries;
    public CheckBox cSoftDrinks;
    public CheckBox cTea;
    public CheckBox cSundae;
    public RadioButton rbNone;
    public RadioButton rb5;
    public RadioButton rb10;
    public RadioButton rb15;
    public Label orderTotal;
    public Button btnOrder;
    public VBox dialogPane;
    public ToggleGroup rbDiscount;

    private double totalAmt;

    @FXML
    public void initialize() {
        rbDiscount = new ToggleGroup();
        rbNone.setToggleGroup(rbDiscount);
        rb5.setToggleGroup(rbDiscount);
        rb10.setToggleGroup(rbDiscount);
        rb15.setToggleGroup(rbDiscount);
        rbNone.setSelected(true);
    }

    @FXML
    private void calculateTotal() {
        totalAmt = 0;

        if(cPizza.isSelected()) {
            totalAmt += 100;
        }
        if(cBurger.isSelected()) {
            totalAmt += 80;
        }
        if(cFries.isSelected()) {
            totalAmt += 65;
        }
        if(cSoftDrinks.isSelected()) {
            totalAmt += 55;
        }
        if(cTea.isSelected()) {
            totalAmt += 50;
        }
        if(cSundae.isSelected()) {
            totalAmt += 40;
        }

        if(rb5.isSelected()) {
            totalAmt -= (totalAmt * 0.05);
        } else if(rb10.isSelected()) {
            totalAmt -= (totalAmt * 0.1);
        }  else if(rb15.isSelected()) {
            totalAmt -= (totalAmt * 0.15);
        }

        orderTotal.setText("The total price is Php " + String.format("%.2f",totalAmt));
        dialogPane.setVisible(true);
    }

    @FXML
    private void orderSuccess() {
        cPizza.setSelected(false);
        cBurger.setSelected(false);
        cFries.setSelected(false);
        cSoftDrinks.setSelected(false);
        cTea.setSelected(false);
        cSundae.setSelected(false);
        rbNone.setSelected(true);
        rb5.setSelected(false);
        rb10.setSelected(false);
        rb15.setSelected(false);
        dialogPane.setVisible(false);
    }
}
