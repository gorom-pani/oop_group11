package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class UpdateSupplierBusinessDetailsController
{
    @javafx.fxml.FXML
    private TextField registrationNumberField;
    @javafx.fxml.FXML
    private ComboBox<String> businessCategoryComboBox;
    @javafx.fxml.FXML
    private TextField tradeLicenseField;
    @javafx.fxml.FXML
    private TextField taxIdField;
    @javafx.fxml.FXML
    private ComboBox<String> paymentTermsComboBox;

    @javafx.fxml.FXML
    public void initialize() {
        businessCategoryComboBox.getItems().addAll("Manufacturer", "Distributor", "Wholesale","Other");
        paymentTermsComboBox.getItems().addAll("Advance","15 Days","30 Days","60 Days");
    }}