package com.skill.main;

import com.skill.entity.Product;
import com.skill.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

/**
 * HQL Demo - Skill 3
 * Demonstrates HQL operations: Sorting, Pagination, Aggregates, GROUP BY, WHERE, LIKE
 */
public class HQLDemo {
    
    public static void main(String[] args) {
        HQLDemo demo = new HQLDemo();
        
        // Add additional Product records (total will be 8-10)
        demo.addProducts();
        
        // Task 3: Sorting by price
        demo.sortProductsByPriceAscending();
        demo.sortProductsByPriceDescending();
        
        // Task 4: Sort by quantity (highest first)
        demo.sortProductsByQuantityDesc();
        
        // Task 5: Pagination
        demo.paginationFirstThree();
        demo.paginationNextThree();
        
        // Task 6: Aggregate operations
        demo.countTotalProducts();
        demo.countProductsWithQuantityGreaterThanZero();
        demo.countProductsGroupedByDescription();
        demo.findMinAndMaxPrice();
        
        // Task 7: GROUP BY
        demo.groupByDescription();
        
        // Task 8: WHERE with price range
        demo.filterByPriceRange(100.0, 500.0);
        
        // Task 9: LIKE queries
        demo.namesStartingWith("L");
        demo.namesEndingWith("p");
        demo.namesContaining("oo");
        demo.namesWithExactLength(5);
        
        // Shutdown
        HibernateUtil.shutdown();
    }
    
    /**
     * Add initial products (some from Skill 2 + additional ones)
     */
    private void addProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.beginTransaction();
        
        // Clear existing products and add fresh ones
        session.createQuery("DELETE FROM Product").executeUpdate();
        
        // Add 8-10 products
        session.persist(new Product("Laptop", "Electronics", 75000.0, 5));
        session.persist(new Product("Mouse", "Accessories", 499.99, 20));
        session.persist(new Product("Keyboard", "Accessories", 1299.0, 15));
        session.persist(new Product("Monitor", "Electronics", 15000.0, 8));
        session.persist(new Product("Headphones", "Audio", 2500.0, 25));
        session.persist(new Product("USB Cable", "Accessories", 150.0, 50));
        session.persist(new Product("Webcam", "Electronics", 3500.0, 12));
        session.persist(new Product("Tablet", "Electronics", 25000.0, 3));
        session.persist(new Product("Speaker", "Audio", 5000.0, 18));
        session.persist(new Product("Phone", "Electronics", 45000.0, 0));
        
        session.getTransaction().commit();
        System.out.println("\n=== Products Added Successfully ===");
        listAllProducts(session);
        
        session.close();
    }
    
    /**
     * Helper method to list all products
     */
    private void listAllProducts(Session session) {
        Query<Product> query = session.createQuery("FROM Product", Product.class);
        List<Product> products = query.getResultList();
        System.out.println("\nAll Products:");
        products.forEach(System.out::println);
    }
    
    /**
     * Task 3a: Sort products by price (Ascending)
     */
    private void sortProductsByPriceAscending() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY price ASC", Product.class);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 3a: Products Sorted by Price (Ascending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        
        session.close();
    }
    
    /**
     * Task 3b: Sort products by price (Descending)
     */
    private void sortProductsByPriceDescending() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY price DESC", Product.class);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 3b: Products Sorted by Price (Descending) ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        
        session.close();
    }
    
    /**
     * Task 4: Sort products by quantity (highest first)
     */
    private void sortProductsByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY quantity DESC", Product.class);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 4: Products Sorted by Quantity (Highest First) ===");
        products.forEach(p -> System.out.println(p.getName() + " - Qty: " + p.getQuantity()));
        
        session.close();
    }
    
    /**
     * Task 5a: Pagination - First 3 products
     */
    private void paginationFirstThree() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY id", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 5a: First 3 Products ===");
        products.forEach(System.out::println);
        
        session.close();
    }
    
    /**
     * Task 5b: Pagination - Next 3 products
     */
    private void paginationNextThree() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product ORDER BY id", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 5b: Next 3 Products ===");
        products.forEach(System.out::println);
        
        session.close();
    }
    
    /**
     * Task 6a: Count total number of products
     */
    private void countTotalProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Long> query = session.createQuery(
            "SELECT COUNT(p) FROM Product p", Long.class);
        Long count = query.getSingleResult();
        
        System.out.println("\n=== Task 6a: Total Number of Products ===");
        System.out.println("Total Products: " + count);
        
        session.close();
    }
    
    /**
     * Task 6b: Count products where quantity > 0
     */
    private void countProductsWithQuantityGreaterThanZero() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Long> query = session.createQuery(
            "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0", Long.class);
        Long count = query.getSingleResult();
        
        System.out.println("\n=== Task 6b: Products with Quantity > 0 ===");
        System.out.println("Products with quantity > 0: " + count);
        
        session.close();
    }
    
    /**
     * Task 6c: Count products grouped by description
     */
    private void countProductsGroupedByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Object[]> query = session.createQuery(
            "SELECT p.description, COUNT(p) FROM Product p GROUP BY p.description", Object.class);
        List<Object[]> results = query.getResultList();
        
        System.out.println("\n=== Task 6c: Count Products Grouped by Description ===");
        for (Object[] row : results) {
            System.out.println(row[0] + ": " + row[1] + " products");
        }
        
        session.close();
    }
    
    /**
     * Task 6d: Find minimum and maximum price
     */
    private void findMinAndMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Double> minQuery = session.createQuery(
            "SELECT MIN(p.price) FROM Product p", Double.class);
        Query<Double> maxQuery = session.createQuery(
            "SELECT MAX(p.price) FROM Product p", Double.class);
        
        Double minPrice = minQuery.getSingleResult();
        Double maxPrice = maxQuery.getSingleResult();
        
        System.out.println("\n=== Task 6d: Minimum and Maximum Price ===");
        System.out.println("Minimum Price: $" + minPrice);
        System.out.println("Maximum Price: $" + maxPrice);
        
        session.close();
    }
    
    /**
     * Task 7: GROUP BY description
     */
    private void groupByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Object[]> query = session.createQuery(
            "SELECT p.description, COUNT(p), AVG(p.price) FROM Product p GROUP BY p.description", Object.class);
        List<Object[]> results = query.getResultList();
        
        System.out.println("\n=== Task 7: GROUP BY Description ===");
        System.out.printf("%-15s | %-10s | %-10s%n", "Description", "Count", "Avg Price");
        System.out.println("------------------------------------------------");
        for (Object[] row : results) {
            System.out.printf("%-15s | %-10d | $%.2f%n", 
                row[0], ((Number)row[1]).intValue(), ((Number)row[2]).doubleValue());
        }
        
        session.close();
    }
    
    /**
     * Task 8: WHERE - Filter products within a price range
     */
    private void filterByPriceRange(Double minPrice, Double maxPrice) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product WHERE price BETWEEN :minPrice AND :maxPrice", Product.class);
        query.setParameter("minPrice", minPrice);
        query.setParameter("maxPrice", maxPrice);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 8: Products in Price Range ($" + minPrice + " - $" + maxPrice + ") ===");
        products.forEach(p -> System.out.println(p.getName() + " - $" + p.getPrice()));
        
        session.close();
    }
    
    /**
     * Task 9a: LIKE - Names starting with certain letters
     */
    private void namesStartingWith(String prefix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product WHERE name LIKE :pattern", Product.class);
        query.setParameter("pattern", prefix + "%");
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 9a: Names Starting with '" + prefix + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
        
        session.close();
    }
    
    /**
     * Task 9b: LIKE - Names ending with certain letters
     */
    private void namesEndingWith(String suffix) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product WHERE name LIKE :pattern", Product.class);
        query.setParameter("pattern", "%" + suffix);
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 9b: Names Ending with '" + suffix + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
        
        session.close();
    }
    
    /**
     * Task 9c: LIKE - Names containing a pattern anywhere
     */
    private void namesContaining(String pattern) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product WHERE name LIKE :pattern", Product.class);
        query.setParameter("pattern", "%" + pattern + "%");
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 9c: Names Containing '" + pattern + "' ===");
        products.forEach(p -> System.out.println(p.getName()));
        
        session.close();
    }
    
    /**
     * Task 9d: LIKE - Names with exact character length
     */
    private void namesWithExactLength(int length) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        
        Query<Product> query = session.createQuery(
            "FROM Product WHERE name LIKE :pattern", Product.class);
        // Create pattern with exact number of underscores
        StringBuilder pattern = new StringBuilder();
        for (int i = 0; i < length; i++) {
            pattern.append("_");
        }
        query.setParameter("pattern", pattern.toString());
        List<Product> products = query.getResultList();
        
        System.out.println("\n=== Task 9d: Names with " + length + " Characters ===");
        products.forEach(p -> System.out.println(p.getName()));
        
        session.close();
    }
}

