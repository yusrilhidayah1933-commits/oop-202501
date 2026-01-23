package com.upb.agripos;

import com.upb.agripos.controller.ProductController;
import com.upb.agripos.dao.JdbcProductDAO;
import com.upb.agripos.dao.ProductDAO;
import com.upb.agripos.service.ProductService;
import com.upb.agripos.view.ProductFormView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;

public class AppJavaFX extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Display greeting in console (Week 1 requirement)
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Hello World, I am Wisnu-240320565     ║");
        System.out.println("║  Agri-POS - Week 12 GUI Dasar          ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        try {
            // Database connection parameters
            String url = "jdbc:postgresql://localhost:5432/agripos_db";
            String user = "postgres";
            String password = "postgres";
            
            // Establish database connection
            System.out.println("Connecting to database...");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("✓ Database connected successfully!");
            
            // Initialize layers (SOLID Principles)
            ProductDAO productDAO = new JdbcProductDAO(connection);
            ProductService productService = new ProductService(productDAO);
            ProductController controller = new ProductController(productService);
            
            // Create GUI
            ProductFormView view = new ProductFormView(controller);
            Scene scene = view.createScene();
            
            // Configure main window
            primaryStage.setTitle("Agri-POS Week 12 - GUI Dasar JavaFX");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(800);
            primaryStage.setMinHeight(500);
            
            // Handle window close event
            primaryStage.setOnCloseRequest(event -> {
                try {
                    if (connection != null && !connection.isClosed()) {
                        connection.close();
                        System.out.println("Database connection closed.");
                    }
                } catch (Exception e) {
                    System.err.println("Error closing connection: " + e.getMessage());
                }
            });
            
            // Show the window
            primaryStage.show();
            
        } catch (Exception e) {
            System.err.println("✗ Application failed to start: " + e.getMessage());
            e.printStackTrace();
            
            // Show error dialog to user
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Startup Error");
            alert.setHeaderText("Aplikasi gagal dimulai");
            alert.setContentText("Error: " + e.getMessage() + 
                               "\n\nPastikan:\n" +
                               "1. PostgreSQL berjalan di localhost:5432\n" +
                               "2. Database 'agripos_db' sudah dibuat\n" +
                               "3. Username/password: postgres/postgres\n" +
                               "4. JDBC driver tersedia di classpath");
            alert.showAndWait();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Starting Agri-POS Application...");
        launch(args);
    }
}