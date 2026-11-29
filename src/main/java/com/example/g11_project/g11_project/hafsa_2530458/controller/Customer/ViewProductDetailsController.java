package com.example.g11_project.g11_project.hafsa_2530458.controller.Customer;

import com.example.g11_project.g11_project.hafsa_2530458.model_class.nonuser.Product;
import com.example.g11_project.g11_project.hafsa_2530458.model_class.user.User;
import javafx.scene.control.*;

import java.awt.event.ActionEvent;

public class ViewProductDetailsController
{
    @javafx.fxml.FXML
    private TableColumn<Product, Boolean> availCol;
    @javafx.fxml.FXML
    private Button searchButton;
    @javafx.fxml.FXML
    private Label availabilityLabel;
    @javafx.fxml.FXML
    private TextField searchField;
    @javafx.fxml.FXML
    private Label productNameLabel;
    @javafx.fxml.FXML
    private TableColumn<Product, String> productIdCol;
    @javafx.fxml.FXML
    private Label productCategoryLabel;
    @javafx.fxml.FXML
    private TableColumn<Product, String> productNameCol;
    @javafx.fxml.FXML
    private TableColumn<Product, Integer> priceCol;
    @javafx.fxml.FXML
    private TableColumn<Product, String> cateCol;
    @javafx.fxml.FXML
    private ComboBox<String> categoryComboBox;
    @javafx.fxml.FXML
    private Label descriptionLabel;
    @javafx.fxml.FXML
    private Label priceLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void checkAvailabilityButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void requestQuotationButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void viewDetailsButton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void placeOrderButton(ActionEvent actionEvent) {
    }
}