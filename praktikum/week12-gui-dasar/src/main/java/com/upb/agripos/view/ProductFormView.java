package com.upb.agripos.view;

import com.upb.agripos.controller.ProductController;
import com.upb.agripos.model.Product;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import java.util.List;

public class ProductFormView {
    private final ProductController controller;
    private TextArea displayArea;
    
    public ProductFormView(ProductController controller) {
        this.controller = controller;
    }
    
    public Scene createScene() {
        // Main container
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f8f9fa, #e9ecef);");
        
        // Header
        Label header = new Label("Agri-POS - Form Produk");
        header.setFont(new Font("Arial", 24));
        header.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50;");
        BorderPane.setAlignment(header, javafx.geometry.Pos.CENTER);
        BorderPane.setMargin(header, new Insets(0, 0, 20, 0));
        root.setTop(header);
        
        // Center: SplitPane untuk Form dan Display
        SplitPane centerPane = new SplitPane();
        centerPane.setDividerPositions(0.4);
        
        // Left: Form Input
        VBox formContainer = createFormSection();
        
        // Right: Display Area
        VBox displayContainer = createDisplaySection();
        
        centerPane.getItems().addAll(formContainer, displayContainer);
        root.setCenter(centerPane);
        
        // Footer: Status Bar
        HBox footer = new HBox();
        footer.setPadding(new Insets(10));
        footer.setStyle("-fx-background-color: #343a40; -fx-border-color: #495057;");
        
        Label status = new Label("Status: Ready | Agri-POS Week 12");
        status.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");
        
        footer.getChildren().add(status);
        root.setBottom(footer);
        
        return new Scene(root, 900, 600);
    }
    
    private VBox createFormSection() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: white; -fx-border-color: #ced4da; -fx-border-radius: 5;");
        
        Label formTitle = new Label("Tambah Produk Baru");
        formTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #495057;");
        
        // Form Grid
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(15);
        grid.setPadding(new Insets(10));
        
        // Form Fields
        TextField txtCode = new TextField();
        txtCode.setPromptText("P001");
        txtCode.setPrefWidth(200);
        
        TextField txtName = new TextField();
        txtName.setPromptText("Beras Premium");
        txtName.setPrefWidth(200);
        
        TextField txtPrice = new TextField();
        txtPrice.setPromptText("50000");
        txtPrice.setPrefWidth(200);
        
        TextField txtStock = new TextField();
        txtStock.setPromptText("100");
        txtStock.setPrefWidth(200);
        
        // Labels
        grid.add(new Label("Kode Produk*:"), 0, 0);
        grid.add(txtCode, 1, 0);
        grid.add(new Label("Nama Produk*:"), 0, 1);
        grid.add(txtName, 1, 1);
        grid.add(new Label("Harga*:"), 0, 2);
        grid.add(txtPrice, 1, 2);
        grid.add(new Label("Stok*:"), 0, 3);
        grid.add(txtStock, 1, 3);
        
        // Buttons
        HBox buttonBox = new HBox(10);
        
        Button btnAdd = new Button("Tambah");
        btnAdd.setStyle("-fx-background-color: #28a745; -fx-text-fill: white; -fx-font-weight: bold;");
        btnAdd.setPrefWidth(100);
        
        Button btnClear = new Button("Clear");
        btnClear.setStyle("-fx-background-color: #6c757d; -fx-text-fill: white;");
        btnClear.setPrefWidth(100);
        
        buttonBox.getChildren().addAll(btnAdd, btnClear);
        grid.add(buttonBox, 1, 4);
        
        // Status label
        Label formStatus = new Label();
        formStatus.setStyle("-fx-text-fill: #dc3545;");
        
        // Event Handlers
        btnAdd.setOnAction(e -> {
            try {
                String code = txtCode.getText().trim();
                String name = txtName.getText().trim();
                double price = Double.parseDouble(txtPrice.getText());
                int stock = Integer.parseInt(txtStock.getText());
                
                if (code.isEmpty() || name.isEmpty()) {
                    formStatus.setText("Kode dan Nama harus diisi!");
                    return;
                }
                
                String result = controller.addProduct(code, name, price, stock);
                formStatus.setText(result);
                
                if (result.contains("berhasil")) {
                    // Refresh display
                    refreshDisplayArea();
                    // Clear form
                    txtCode.clear();
                    txtName.clear();
                    txtPrice.clear();
                    txtStock.clear();
                    txtCode.requestFocus();
                }
                
            } catch (NumberFormatException ex) {
                formStatus.setText("Error: Harga dan Stok harus angka!");
            }
        });
        
        btnClear.setOnAction(e -> {
            txtCode.clear();
            txtName.clear();
            txtPrice.clear();
            txtStock.clear();
            formStatus.setText("");
            txtCode.requestFocus();
        });
        
        // Enter key support
        txtCode.setOnAction(e -> txtName.requestFocus());
        txtName.setOnAction(e -> txtPrice.requestFocus());
        txtPrice.setOnAction(e -> txtStock.requestFocus());
        txtStock.setOnAction(e -> btnAdd.fire());
        
        vbox.getChildren().addAll(formTitle, grid, formStatus);
        return vbox;
    }
    
    private VBox createDisplaySection() {
        VBox vbox = new VBox(15);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: white; -fx-border-color: #ced4da; -fx-border-radius: 5;");
        
        Label displayTitle = new Label("Daftar Produk");
        displayTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #495057;");
        
        // Display Area
        displayArea = new TextArea();
        displayArea.setEditable(false);
        displayArea.setWrapText(true);
        displayArea.setStyle("""
            -fx-font-family: 'Consolas', monospace;
            -fx-font-size: 12px;
            -fx-control-inner-background: #f8f9fa;
        """);
        
        // Refresh button
        Button btnRefresh = new Button("Refresh Data");
        btnRefresh.setStyle("-fx-background-color: #17a2b8; -fx-text-fill: white;");
        btnRefresh.setOnAction(e -> refreshDisplayArea());
        
        vbox.getChildren().addAll(displayTitle, displayArea, btnRefresh);
        
        // Load initial data
        refreshDisplayArea();
        
        return vbox;
    }
    
    private void refreshDisplayArea() {
        try {
            List<Product> products = controller.getAllProducts();
            StringBuilder sb = new StringBuilder();
            
            sb.append(String.format("%-60s\n", "=".repeat(60)));
            sb.append(String.format("%-10s %-25s %-15s %-10s\n", 
                "KODE", "NAMA", "HARGA", "STOK"));
            sb.append(String.format("%-60s\n", "-".repeat(60)));
            
            if (products.isEmpty()) {
                sb.append("Tidak ada data produk.\n");
            } else {
                for (Product p : products) {
                    sb.append(String.format("%-10s %-25s Rp %-12.0f %-10d\n",
                        p.getCode(), 
                        p.getName().length() > 25 ? p.getName().substring(0, 22) + "..." : p.getName(),
                        p.getPrice(), 
                        p.getStock()));
                }
            }
            
            sb.append(String.format("%-60s\n", "=".repeat(60)));
            sb.append(String.format("Total: %d produk\n", products.size()));
            
            displayArea.setText(sb.toString());
        } catch (Exception e) {
            displayArea.setText("Error loading products: " + e.getMessage());
        }
    }
}