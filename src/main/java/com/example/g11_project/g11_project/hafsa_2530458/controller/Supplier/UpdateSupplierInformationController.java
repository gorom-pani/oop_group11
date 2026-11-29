package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class UpdateSupplierInformationController
{
    @javafx.fxml.FXML
    private TextField contactPersonField;
    @javafx.fxml.FXML
    private TextField companyNameField;
    @javafx.fxml.FXML
    private ComboBox<String> businessTypeComboBox;
    @javafx.fxml.FXML
    private TextField emailField;
    @javafx.fxml.FXML
    private TextField phoneField;

    @javafx.fxml.FXML
    public void initialize() {
        businessTypeComboBox.getItems().addAll("Manufacturer", "Distributor", "Wholesale","Other");
    }}