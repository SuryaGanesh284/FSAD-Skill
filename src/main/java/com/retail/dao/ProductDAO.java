package com.retail.dao;

import com.retail.entity.Product;
import com.retail.util.HibernateUtil;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

/**
 * Data Access Object for Product entity
 * Implements all CRUD operations using Hibernate
 */
public class ProductDAO {
    
    /**
     * Create - Insert a new product into the database
     */
    public Long createProduct(Product product) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        Long productId = null;
        
        try {
            transaction = session.beginTransaction();
            productId = (Long) session.save(product);
            transaction.commit();
            System.out.println("Product created successfully with ID: " + productId);
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error creating product: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return productId;
    }
    
    /**
     * Read - Retrieve a product by ID
     */
    public Product getProductById(Long id) {
        Session session = HibernateUtil.getSession();
        Product product = null;
        
        try {
            product = session.get(Product.class, id);
            if (product != null) {
                System.out.println("Product retrieved: " + product);
            } else {
                System.out.println("Product not found with ID: " + id);
            }
        } catch (HibernateException e) {
            System.err.println("Error retrieving product: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return product;
    }
    
    /**
     * Read - Retrieve all products
     */
    public List<Product> getAllProducts() {
        Session session = HibernateUtil.getSession();
        List<Product> products = null;
        
        try {
            products = session.createQuery("FROM Product", Product.class).getResultList();
            System.out.println("Total products retrieved: " + products.size());
        } catch (HibernateException e) {
            System.err.println("Error retrieving all products: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return products;
    }
    
    /**
     * Update - Update an existing product
     */
    public boolean updateProduct(Product product) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        boolean success = false;
        
        try {
            transaction = session.beginTransaction();
            session.update(product);
            transaction.commit();
            System.out.println("Product updated successfully: " + product);
            success = true;
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating product: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return success;
    }
    
    /**
     * Update - Update only the price of a product
     */
    public boolean updateProductPrice(Long id, Double newPrice) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        boolean success = false;
        
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setPrice(newPrice);
                session.update(product);
                transaction.commit();
                System.out.println("Product price updated successfully for ID: " + id);
                success = true;
            } else {
                System.out.println("Product not found with ID: " + id);
            }
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating product price: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return success;
    }
    
    /**
     * Update - Update only the quantity of a product
     */
    public boolean updateProductQuantity(Long id, Integer newQuantity) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        boolean success = false;
        
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                product.setQuantity(newQuantity);
                session.update(product);
                transaction.commit();
                System.out.println("Product quantity updated successfully for ID: " + id);
                success = true;
            } else {
                System.out.println("Product not found with ID: " + id);
            }
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error updating product quantity: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return success;
    }
    
    /**
     * Delete - Delete a product by ID
     */
    public boolean deleteProduct(Long id) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = null;
        boolean success = false;
        
        try {
            transaction = session.beginTransaction();
            Product product = session.get(Product.class, id);
            if (product != null) {
                session.delete(product);
                transaction.commit();
                System.out.println("Product deleted successfully with ID: " + id);
                success = true;
            } else {
                System.out.println("Product not found with ID: " + id);
            }
        } catch (HibernateException e) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println("Error deleting product: " + e.getMessage());
            e.printStackTrace();
        } finally {
            session.close();
        }
        return success;
    }
}
