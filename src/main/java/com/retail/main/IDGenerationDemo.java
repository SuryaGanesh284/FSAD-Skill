package com.retail.main;

import com.retail.entity.Product;
import com.retail.entity.ProductIdentity;
import com.retail.entity.ProductSequence;
import com.retail.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 * Demonstration of different ID Generation Strategies
 * 
 * This class shows how AUTO, IDENTITY, and SEQUENCE strategies work differently
 */
public class IDGenerationDemo {
    
    public static void main(String[] args) {
        System.out.println("===========================================");
        System.out.println("  ID Generation Strategies Demonstration");
        System.out.println("===========================================\n");
        
        Session session = HibernateUtil.getSession();
        
        try {
            // ========================================
            // 1. AUTO Strategy (Product entity)
            // ========================================
            System.out.println(">>> AUTO Strategy (GenerationType.AUTO):");
            System.out.println("    Hibernate chooses the best strategy based on database dialect");
            System.out.println("    For H2, it typically uses SEQUENCE internally\n");
            
            Transaction tx1 = session.beginTransaction();
            
            Product product1 = new Product("Laptop", "Gaming Laptop", 1500.00, 10);
            Product product2 = new Product("Mouse", "Wireless Mouse", 25.00, 100);
            Product product3 = new Product("Keyboard", "Mechanical Keyboard", 80.00, 50);
            
            session.save(product1);
            session.save(product2);
            session.save(product3);
            
            tx1.commit();
            
            System.out.println("Products saved with AUTO strategy:");
            System.out.println("  Product 1 ID: " + product1.getId());
            System.out.println("  Product 2 ID: " + product2.getId());
            System.out.println("  Product 3 ID: " + product3.getId());
            
            // ========================================
            // 2. IDENTITY Strategy
            // ========================================
            System.out.println("\n>>> IDENTITY Strategy (GenerationType.IDENTITY):");
            System.out.println("    Uses database auto-increment column");
            System.out.println("    ID is generated when the row is inserted\n");
            
            Transaction tx2 = session.beginTransaction();
            
            ProductIdentity pIdentity1 = new ProductIdentity("Phone", "Smartphone", 699.00, 75);
            ProductIdentity pIdentity2 = new ProductIdentity("Tablet", "10-inch Tablet", 399.00, 30);
            ProductIdentity pIdentity3 = new ProductIdentity("Watch", "Smart Watch", 199.00, 60);
            
            session.save(pIdentity1);
            session.save(pIdentity2);
            session.save(pIdentity3);
            
            tx2.commit();
            
            System.out.println("Products saved with IDENTITY strategy:");
            System.out.println("  ProductIdentity 1 ID: " + pIdentity1.getId());
            System.out.println("  ProductIdentity 2 ID: " + pIdentity2.getId());
            System.out.println("  ProductIdentity 3 ID: " + pIdentity3.getId());
            
            // ========================================
            // 3. SEQUENCE Strategy
            // ========================================
            System.out.println("\n>>> SEQUENCE Strategy (GenerationType.SEQUENCE):");
            System.out.println("    Uses database sequence to generate unique IDs");
            System.out.println("    ID is generated before the row is inserted\n");
            
            Transaction tx3 = session.beginTransaction();
            
            ProductSequence pSeq1 = new ProductSequence("Monitor", "27-inch 4K", 450.00, 25);
            ProductSequence pSeq2 = new ProductSequence("Speaker", "Bluetooth Speaker", 75.00, 80);
            ProductSequence pSeq3 = new ProductSequence("Headphones", "Noise Cancelling", 250.00, 40);
            
            session.save(pSeq1);
            session.save(pSeq2);
            session.save(pSeq3);
            
            tx3.commit();
            
            System.out.println("Products saved with SEQUENCE strategy:");
            System.out.println("  ProductSequence 1 ID: " + pSeq1.getId());
            System.out.println("  ProductSequence 2 ID: " + pSeq2.getId());
            System.out.println("  ProductSequence 3 ID: " + pSeq3.getId());
            
            // Summary
            System.out.println("\n===========================================");
            System.out.println("  Summary of ID Generation Strategies");
            System.out.println("===========================================");
            System.out.println("\n1. AUTO:");
            System.out.println("   - Hibernate chooses the best strategy");
            System.out.println("   - For H2: typically uses SEQUENCE");
            System.out.println("   - Flexible and portable across databases");
            System.out.println("\n2. IDENTITY:");
            System.out.println("   - Uses database auto-increment");
            System.out.println("   - ID is generated after INSERT (batch inserts not supported)");
            System.out.println("   - Not supported by all databases");
            System.out.println("\n3. SEQUENCE:");
            System.out.println("   - Uses database sequence object");
            System.out.println("   - ID is generated before INSERT");
            System.out.println("   - Best performance for high-volume inserts");
            System.out.println("   - Supported by most databases (Oracle, PostgreSQL, H2)");
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
            HibernateUtil.shutdown();
        }
    }
}
