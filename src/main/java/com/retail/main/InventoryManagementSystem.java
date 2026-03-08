package com.retail.main;

import com.retail.dao.ProductDAO;
import com.retail.entity.Product;
import com.retail.util.HibernateUtil;

import java.util.List;

/**
 * Main class to demonstrate Hibernate CRUD Operations
 * for the Retail Inventory System
 */
public class InventoryManagementSystem {
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  Retail Inventory System - Hibernate CRUD");
        System.out.println("===========================================\n");
        
        ProductDAO productDAO = new ProductDAO();
        
        try {
            // ========================================
            // 1. CREATE - Insert multiple products
            // ========================================
            System.out.println(">>> STEP 1: Creating new products...\n");
            
            Product product1 = new Product(
                "Laptop", 
                "High-performance laptop with 16GB RAM", 
                999.99, 
                50
            );
            Long id1 = productDAO.createProduct(product1);
            
            Product product2 = new Product(
                "Smartphone", 
                "Latest model with 5G capability", 
                699.99, 
                100
            );
            Long id2 = productDAO.createProduct(product2);
            
            Product product3 = new Product(
                "Tablet", 
                "10-inch display tablet with stylus support", 
                449.99, 
                75
            );
            Long id3 = productDAO.createProduct(product3);
            
            Product product4 = new Product(
                "Wireless Mouse", 
                "Ergonomic wireless mouse", 
                29.99, 
                200
            );
            Long id4 = productDAO.createProduct(product4);
            
            Product product5 = new Product(
                "USB-C Cable", 
                "Fast charging USB-C cable", 
                12.99, 
                500
            );
            Long id5 = productDAO.createProduct(product5);
            
            System.out.println("\n>>> All products created successfully!\n");
            
            // ========================================
            // 2. READ - Retrieve a product by ID
            // ========================================
            System.out.println(">>> STEP 2: Retrieving product by ID...\n");
            Product retrievedProduct = productDAO.getProductById(id2);
            
            // Retrieve all products
            System.out.println("\n>>> Retrieving all products...\n");
            List<Product> allProducts = productDAO.getAllProducts();
            System.out.println("\nAll Products in Database:");
            System.out.println("--------------------------");
            for (Product p : allProducts) {
                System.out.println(p);
            }
            
            // ========================================
            // 3. UPDATE - Update price or quantity
            // ========================================
            System.out.println("\n>>> STEP 3: Updating product...\n");
            
            // Update price
            System.out.println("Updating price for product ID " + id1 + "...");
            productDAO.updateProductPrice(id1, 1099.99);
            
            // Update quantity
            System.out.println("Updating quantity for product ID " + id2 + "...");
            productDAO.updateProductQuantity(id2, 150);
            
            // Update entire product object
            Product productToUpdate = productDAO.getProductById(id3);
            if (productToUpdate != null) {
                productToUpdate.setPrice(399.99);
                productToUpdate.setQuantity(60);
                productDAO.updateProduct(productToUpdate);
            }
            
            // Verify updates
            System.out.println("\n>>> Verifying updates...\n");
            Product updatedProduct = productDAO.getProductById(id1);
            System.out.println("Updated Product 1: " + updatedProduct);
            
            // ========================================
            // 4. DELETE - Delete a discontinued product
            // ========================================
            System.out.println("\n>>> STEP 4: Deleting discontinued product...\n");
            
            // Delete product by ID (assuming product5 is discontinued)
            System.out.println("Deleting product with ID " + id5 + "...");
            boolean deleted = productDAO.deleteProduct(id5);
            
            if (deleted) {
                System.out.println("Product deleted successfully!");
            }
            
            // Verify deletion - try to retrieve deleted product
            System.out.println("\n>>> Verifying deletion...\n");
            Product deletedProduct = productDAO.getProductById(id5);
            if (deletedProduct == null) {
                System.out.println("Confirmed: Product with ID " + id5 + " no longer exists.");
            }
            
            // ========================================
            // 5. Display final product list
            // ========================================
            System.out.println("\n>>> Final Product List:\n");
            List<Product> finalProducts = productDAO.getAllProducts();
            System.out.println("\nRemaining Products in Database:");
            System.out.println("---------------------------------");
            for (Product p : finalProducts) {
                System.out.println(p);
            }
            
            System.out.println("\n===========================================");
            System.out.println("  All CRUD Operations Completed Successfully!");
            System.out.println("===========================================");
            
        } catch (Exception e) {
            System.err.println("Error in main: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Clean up - close SessionFactory
            HibernateUtil.shutdown();
            System.out.println("\nSessionFactory closed. Application terminated.");
        }
    }
}
