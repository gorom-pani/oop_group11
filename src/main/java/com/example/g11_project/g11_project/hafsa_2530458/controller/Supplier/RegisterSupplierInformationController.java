package com.example.g11_project.g11_project.hafsa_2530458.controller.Supplier;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.awt.event.ActionEvent;

public class RegisterSupplierInformationController
{
    @javafx.fxml.FXML
    private TextField contactPersonTextField;
    @javafx.fxml.FXML
    private ComboBox<String> businessTypeComboBox;
    @javafx.fxml.FXML
    private TextField registrationField;
    @javafx.fxml.FXML
    private TextField companyNameTextField;
    @javafx.fxml.FXML
    private TextField emailField;
    @javafx.fxml.FXML
    private TextField supplierIdTextField;
    @javafx.fxml.FXML
    private TextField phoneField;
    @javafx.fxml.FXML
    private Label messLabel;

    @javafx.fxml.FXML
    public void initialize() {
        businessTypeComboBox.getItems().addAll("Manufacturer", "Distributor", "Wholesale","Other");
    }

    @javafx.fxml.FXML
    public void clearButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void registerButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButton(ActionEvent actionEvent) {
    }
}