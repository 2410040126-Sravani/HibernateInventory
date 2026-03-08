package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        int id1 = p1.getId();
        int id2 = p2.getId();

        // Retrieve Product
        Product product = dao.getProduct(id1);
        if(product != null){
            System.out.println("Product ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Description: " + product.getDescription());
            System.out.println("Price: " + product.getPrice());
            System.out.println("Quantity: " + product.getQuantity());
        }

        // Update Product
        dao.updateProduct(id1, 72000, 8);

        // Delete Product
        dao.deleteProduct(id2);
    }
}