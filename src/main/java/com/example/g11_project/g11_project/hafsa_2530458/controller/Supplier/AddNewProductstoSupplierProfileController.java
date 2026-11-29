package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class AddNewProductstoSupplierProfileController
{
    @javafx.fxml.FXML
    private TextField productNameField;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private TextField productIdField;
    @javafx.fxml.FXML
    private TextField priceField;

    @javafx.fxml.FXML
    public void initialize() {
        categoryComboBox.getItems().addAll(
                "Raw Materials",
                "Clay",
                "Glaze",
                "Ceramic Tiles",
                "Ceramic Bricks",
                "Other"
        );
    }}