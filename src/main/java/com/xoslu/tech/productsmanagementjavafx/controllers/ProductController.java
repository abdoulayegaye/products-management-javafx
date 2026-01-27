package com.xoslu.tech.productsmanagementjavafx.controllers;

import com.xoslu.tech.productsmanagementjavafx.entities.Category;
import com.xoslu.tech.productsmanagementjavafx.entities.Product;
import com.xoslu.tech.productsmanagementjavafx.services.CategoryService;
import com.xoslu.tech.productsmanagementjavafx.services.ProductService;
import com.xoslu.tech.productsmanagementjavafx.services.impl.CategoryServiceImpl;
import com.xoslu.tech.productsmanagementjavafx.services.impl.ProductServiceImpl;
import com.xoslu.tech.productsmanagementjavafx.tools.Notification;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.util.StringConverter;
import tray.notification.NotificationType;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class ProductController implements Initializable {

    int id;
    private CategoryService categoryService = new CategoryServiceImpl();
    private ProductService productService = new ProductServiceImpl();

    @FXML
    private ComboBox<Category> categorieCbx;

    @FXML
    private TableColumn<Product, String> categorieCol;

    @FXML
    private TableColumn<Product, String> descriptionCol;

    @FXML
    private TextField descriptionTfd;

    @FXML
    private Button effacerBtn;

    @FXML
    private Button enregistrerBtn;

    @FXML
    private TableColumn<Product, String> idCol;

    @FXML
    private Button modifierBtn;

    @FXML
    private TableColumn<Product, String> montantCol;

    @FXML
    private TableColumn<Product, String> nomCol;

    @FXML
    private TextField nomTfd;

    @FXML
    private TableColumn<Product, String> prixCol;

    @FXML
    private TextField prixTfd;

    @FXML
    private TableView<Product> produitsTbv;

    @FXML
    private TableColumn<Product, String> quantiteCol;

    @FXML
    private TextField quantiteTfd;

    @FXML
    private Button supprimerBtn;

    @FXML
    void clearAction(ActionEvent event) {
        clearFields();
    }

    @FXML
    void deleteAction(ActionEvent event) {
        productService.deleteProduct(id);
        loadProducts();
        Notification.showNotification(NotificationType.SUCCESS, "Succés", "Produit supprimé avec succés");
        enregistrerBtn.setDisable(false);
        clearFields();
    }

    @FXML
    void getData(MouseEvent event) {
        Product p = produitsTbv.getSelectionModel().getSelectedItem();
        id = p.getId();
        nomTfd.setText(p.getName());
        descriptionTfd.setText(p.getDescription());
        prixTfd.setText(String.valueOf(p.getPrice()));
        quantiteTfd.setText(String.valueOf(p.getQuantity()));
        categorieCbx.getSelectionModel().select(p.getCategory());
        enregistrerBtn.setDisable(true);
    }

    @FXML
    void saveAction(ActionEvent event) {
        productService.createProduct(getProduct());
        Notification.showNotification(NotificationType.SUCCESS, "Succés", "Produit créé avec succés");
        clearFields();
        loadProducts();
    }

    @FXML
    void updateAction(ActionEvent event) {
        Product p = getProduct();
        p.setId(id);
        productService.updateProduct(p);
        loadProducts();
        Notification.showNotification(NotificationType.SUCCESS, "Succés", "Produit modifié avec succés");
        enregistrerBtn.setDisable(false);
        clearFields();
    }

    public void loadCategories(){
        List<Category> categories = categoryService.getAllCategories();
        ObservableList<Category> items = FXCollections.observableArrayList(categories);
        categorieCbx.setItems(items);
        categorieCbx.setConverter(new StringConverter<Category>() {
            @Override
            public String toString(Category category) {
                return category == null ? "" : category.getName();
            }

            @Override
            public Category fromString(String string) {
                return null;
            }
        });
    }

    public void loadProducts(){
        List<Product> products = productService.getProducts();
        ObservableList<Product> items = FXCollections.observableArrayList(products);
        produitsTbv.setItems(items);
        idCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getId())));
        nomCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        descriptionCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDescription()));
        prixCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getPrice())));
        quantiteCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getQuantity())));
        categorieCol.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategory().getName()));
        montantCol.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getPrice() * cellData.getValue().getQuantity())));
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        loadCategories();
        loadProducts();
    }

    public void clearFields(){
        nomTfd.clear();
        descriptionTfd.clear();
        prixTfd.setText("");
        quantiteTfd.setText("");
        categorieCbx.setPromptText("Sélectionner une catégorie");
    }

    private Product getProduct() {
        String name = nomTfd.getText();
        String description = descriptionTfd.getText();
        double price = Double.parseDouble(prixTfd.getText());
        int quantity = Integer.parseInt(quantiteTfd.getText());
        Category category = categorieCbx.getValue();
        Product product = new Product(name, description, price, quantity, category);
        return product;
    }
}
