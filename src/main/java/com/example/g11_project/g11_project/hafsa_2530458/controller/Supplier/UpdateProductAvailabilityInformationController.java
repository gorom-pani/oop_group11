package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class UpdateProductAvailabilityInformationController
{
    @javafx.fxml.FXML
    private TextField leadTimeField;
    @javafx.fxml.FXML
    private ComboBox<Boolean> availabilityComboBox;
    @javafx.fxml.FXML
    private TextField availableQuantityField;
    @javafx.fxml.FXML
    private TextField minimumOrderField;
    @javafx.fxml.FXML
    private ComboBox<String> productComboBox;
    @javafx.fxml.FXML
    private DatePicker restockingDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
        availabilityComboBox.getItems().addAll(true, false);
        availabilityComboBox.setValue(true);
        productComboBox.getItems().addAll(
                "Ceramic Tiles",
                "Ceramic Bricks",
                "Clay Products",
                "Glazed Tiles"
        );
    }}