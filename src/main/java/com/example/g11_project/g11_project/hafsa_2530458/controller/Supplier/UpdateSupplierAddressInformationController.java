package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class UpdateSupplierAddressInformationController
{
    @javafx.fxml.FXML
    private TextField streetField;
    @javafx.fxml.FXML
    private TextField cityField;
    @javafx.fxml.FXML
    private TextField postalCodeField;
    @javafx.fxml.FXML
    private TextField districtField;
    @javafx.fxml.FXML
    private TextArea deliveryAddressArea;
    @javafx.fxml.FXML
    private TextField countryField;

    @javafx.fxml.FXML
    public void initialize() {
        deliveryAddressArea.setPromptText("Enter your delivery address...");
        deliveryAddressArea.setWrapText(true);
    }}

