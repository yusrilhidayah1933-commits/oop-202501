package com.upb.agripos.view;

import com.upb.agripos.controller.ProductController;
import com.upb.agripos.model.Product;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.util.converter.DoubleStringConverter;
import javafx.util.converter.IntegerStringConverter;

public class ProductTableView {
    private final ProductController controller;
    private TableView<Product> tableView;
    private TextField txtCode, txtName, txtPrice, txtStock;
    private Label statusLabel;
    
    public ProductTableView(ProductController controller) {
        this.controller = controller;
    }
    
    public Scene createScene() {
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f5f7fa, #c3cfe2);");
        
        // Header
        Label header = new Label("Agri-POS - TableView dengan Lambda Expression");
        header.setFont(new Font("Arial", 24));
        header.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        BorderPane.setAlignment(header, javafx.geometry.Pos.CENTER);
        BorderPane.setMargin(header, new Insets(0, 0, 20, 0));
        root.setTop(header);
        
        // Center: TableView
        VBox centerContainer = new VBox(15);
        centerContainer.setPadding(new Insets(15));
        
        // Create TableView
        tableView = createTableView();
        
        // Form untuk CRUD operations
        GridPane formGrid = createForm();
        
        // Buttons container
        HBox buttonBox = createButtonBox();
        
        // Status Label
        statusLabel = new Label("Status: Ready");
        statusLabel.setStyle("-fx-font-style: italic; -fx-text-fill: #6c757d;");
        
        centerContainer.getChildren().addAll(tableView, formGrid, buttonBox, statusLabel);
        root.setCenter(centerContainer);
        
        // Footer
        HBox footer = new HBox();
        footer.setPadding(new Insets(10));
        footer.setStyle("-fx-background-color: #343a40;");
        
        Label footerLabel = new Label("Agri-POS Week 13 - TableView & Lambda Expression | Total Produk: " + 
                                    controller.getProductList().size());
        footerLabel.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");
        
        footer.getChildren().add(footerLabel);
        root.setBottom(footer);
        
        return new Scene(root, 1000, 700);
    }
    
    private TableView<Product> createTableView() {
        TableView<Product> table = new TableView<>();
        table.setEditable(false);
        table.setPrefHeight(300);
        table.setPlaceholder(new Label("Tidak ada data produk"));
        
        // Column untuk Kode
        TableColumn<Product, String> codeCol = new TableColumn<>("Kode");
        codeCol.setCellValueFactory(new PropertyValueFactory<>("code"));
        codeCol.setPrefWidth(100);
        codeCol.setStyle("-fx-alignment: CENTER;");
        
        // Column untuk Nama
        TableColumn<Product, String> nameCol = new TableColumn<>("Nama Produk");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setPrefWidth(250);
        
        // Column untuk Harga dengan formatting
        TableColumn<Product, Double> priceCol = new TableColumn<>("Harga");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setPrefWidth(150);
        priceCol.setStyle("-fx-alignment: CENTER_RIGHT;");
        priceCol.setCellFactory(col -> new TableCell<Product, Double>() {
            @Override
            protected void updateItem(Double price, boolean empty) {
                super.updateItem(price, empty);
                if (empty || price == null) {
                    setText(null);
                } else {
                    setText(String.format("Rp %,.2f", price));
                }
            }
        });
        
        // Column untuk Stok
        TableColumn<Product, Integer> stockCol = new TableColumn<>("Stok");
        stockCol.setCellValueFactory(new PropertyValueFactory<>("stock"));
        stockCol.setPrefWidth(80);
        stockCol.setStyle("-fx-alignment: CENTER;");
        
        // Add columns to table
        table.getColumns().addAll(codeCol, nameCol, priceCol, stockCol);
        
        // Set items dengan ObservableList
        table.setItems(controller.getProductList());
        
        // Selection listener dengan lambda
        table.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    populateFormForEdit(newSelection);
                }
            }
        );
        
        return table;
    }
    
    private GridPane createForm() {
        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(10);
        grid.setPadding(new Insets(15));
        grid.setStyle("""
            -fx-background-color: white;
            -fx-border-color: #dee2e6;
            -fx-border-radius: 5;
            -fx-border-width: 1;
            """);
        
        // Form fields
        txtCode = new TextField();
        txtCode.setPromptText("P001");
        txtCode.setPrefWidth(150);
        
        txtName = new TextField();
        txtName.setPromptText("Beras Premium");
        txtName.setPrefWidth(250);
        
        txtPrice = new TextField();
        txtPrice.setPromptText("50000");
        txtPrice.setPrefWidth(150);
        
        txtStock = new TextField();
        txtStock.setPromptText("100");
        txtStock.setPrefWidth(100);
        
        // Labels
        Label formTitle = new Label("Form Produk");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #495057;");
        grid.add(formTitle, 0, 0, 2, 1);
        
        grid.add(new Label("Kode Produk:"), 0, 1);
        grid.add(txtCode, 1, 1);
        
        grid.add(new Label("Nama Produk:"), 0, 2);
        grid.add(txtName, 1, 2);
        
        grid.add(new Label("Harga (Rp):"), 0, 3);
        grid.add(txtPrice, 1, 3);
        
        grid.add(new Label("Stok:"), 0, 4);
        grid.add(txtStock, 1, 4);
        
        return grid;
    }
    
    private HBox createButtonBox() {
        HBox buttonBox = new HBox(10);
        buttonBox.setPadding(new Insets(10));
        buttonBox.setAlignment(javafx.geometry.Pos.CENTER);
        
        // Menggunakan Lambda Expressions untuk semua button handlers
        Button btnAdd = new Button("Tambah Produk");
        btnAdd.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
        btnAdd.setOnAction(e -> addProduct());
        
        Button btnUpdate = new Button("Update Produk");
        btnUpdate.setStyle("-fx-background-color: #17a2b8; -fx-text-fill: white;");
        btnUpdate.setOnAction(e -> updateProduct());
        
        Button btnDelete = new Button("Hapus Produk");
        btnDelete.setStyle("-fx-background-color: #dc3545; -fx-text-fill: white;");
        btnDelete.setOnAction(e -> deleteSelectedProduct());
        
        Button btnClear = new Button("Clear Form");
        btnClear.setStyle("-fx-background-color: #6c757d; -fx-text-fill: white;");
        btnClear.setOnAction(e -> clearForm());
        
        Button btnRefresh = new Button("Refresh Data");
        btnRefresh.setStyle("-fx-background-color: #ffc107; -fx-text-fill: black;");
        btnRefresh.setOnAction(e -> refreshData());
        
        // Lambda untuk Enter key di form fields
        txtCode.setOnAction(e -> txtName.requestFocus());
        txtName.setOnAction(e -> txtPrice.requestFocus());
        txtPrice.setOnAction(e -> txtStock.requestFocus());
        txtStock.setOnAction(e -> btnAdd.fire());
        
        buttonBox.getChildren().addAll(btnAdd, btnUpdate, btnDelete, btnClear, btnRefresh);
        return buttonBox;
    }
    
    private void addProduct() {
        try {
            String code = txtCode.getText().trim();
            String name = txtName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());
            
            String result = controller.addProduct(code, name, price, stock);
            statusLabel.setText(result);
            
            if (result.contains("berhasil")) {
                clearForm();
                showAlert(Alert.AlertType.INFORMATION, "Success", result);
                updateFooter();
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Error: Harga dan Stok harus angka!");
            showAlert(Alert.AlertType.ERROR, "Input Error", "Harga dan Stok harus berupa angka!");
        }
    }
    
    private void updateProduct() {
        try {
            String code = txtCode.getText().trim();
            String name = txtName.getText().trim();
            double price = Double.parseDouble(txtPrice.getText());
            int stock = Integer.parseInt(txtStock.getText());
            
            String result = controller.updateProduct(code, name, price, stock);
            statusLabel.setText(result);
            
            if (result.contains("berhasil")) {
                clearForm();
                showAlert(Alert.AlertType.INFORMATION, "Success", result);
                updateFooter();
            }
        } catch (NumberFormatException e) {
            statusLabel.setText("Error: Harga dan Stok harus angka!");
            showAlert(Alert.AlertType.ERROR, "Input Error", "Harga dan Stok harus berupa angka!");
        }
    }
    
    private void deleteSelectedProduct() {
        Product selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            deleteProductWithConfirmation(selected);
        } else {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih produk yang akan dihapus!");
        }
    }
    
    private void deleteProductWithConfirmation(Product product) {
        Alert confirmDialog = new Alert(Alert.AlertType.CONFIRMATION);
        confirmDialog.setTitle("Konfirmasi Hapus");
        confirmDialog.setHeaderText("Hapus Produk");
        confirmDialog.setContentText("Yakin hapus produk: " + product.getName() + " (" + product.getCode() + ")?");
        
        // Lambda expression untuk button handler
        confirmDialog.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                String result = controller.deleteProduct(product.getCode());
                statusLabel.setText(result);
                
                if (result.contains("berhasil")) {
                    showAlert(Alert.AlertType.INFORMATION, "Success", result);
                    updateFooter();
                }
            }
        });
    }
    
    private void populateFormForEdit(Product product) {
        txtCode.setText(product.getCode());
        txtName.setText(product.getName());
        txtPrice.setText(String.valueOf(product.getPrice()));
        txtStock.setText(String.valueOf(product.getStock()));
        statusLabel.setText("Mengedit: " + product.getName());
    }
    
    private void clearForm() {
        txtCode.clear();
        txtName.clear();
        txtPrice.clear();
        txtStock.clear();
        tableView.getSelectionModel().clearSelection();
        statusLabel.setText("Status: Ready");
        txtCode.requestFocus();
    }
    
    private void refreshData() {
        controller.refreshData();
        statusLabel.setText("Data diperbarui");
        updateFooter();
    }
    
    private void updateFooter() {
        // Method ini akan dipanggil dari AppJavaFX
    }
    
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}