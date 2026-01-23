package com.upb.agripos;

import com.upb.agripos.controller.ProductController;
import com.upb.agripos.dao.JdbcProductDAO;
import com.upb.agripos.dao.ProductDAO;
import com.upb.agripos.service.ProductService;
import com.upb.agripos.view.ProductTableView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.DriverManager;

public class AppJavaFX extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Console output sesuai requirement Bab 1
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  Hello World, I am Wisnu-240320565     ║");
        System.out.println("║  Agri-POS - Week 13 TableView          ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        try {
            // Database connection
            String url = "jdbc:postgresql://localhost:5432/agripos_db";
            String user = "postgres";
            String password = "postgres";
            
            System.out.println("Connecting to database...");
            Connection connection = DriverManager.getConnection(url, user, password);
            System.out.println("✓ Database connected successfully!");
            
            // Initialize layers dengan Dependency Injection
            ProductDAO productDAO = new JdbcProductDAO(connection);
            ProductService productService = new ProductService(productDAO);
            ProductController controller = new ProductController(productService);
            
            // Create TableView GUI
            ProductTableView view = new ProductTableView(controller);
            Scene scene = view.createScene();
            
            // Configure stage
            primaryStage.setTitle("Agri-POS Week 13 - TableView & Lambda Expressions");
            primaryStage.setScene(scene);
            primaryStage.setMinWidth(900);
            primaryStage.setMinHeight(600);
            
            // Handle window close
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
            
            // Show window
            primaryStage.show();
            
        } catch (Exception e) {
            System.err.println("✗ Application failed to start: " + e.getMessage());
            
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Startup Error");
            alert.setHeaderText("Aplikasi gagal dimulai");
            alert.setContentText("Error: " + e.getMessage() + 
                               "\n\nPastikan PostgreSQL berjalan di:\n" +
                               "• Host: localhost:5432\n" +
                               "• Database: agripos_db\n" +
                               "• Username/password: postgres/postgres");
            alert.showAndWait();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("Starting Agri-POS Week 13...");
        launch(args);
    }
}