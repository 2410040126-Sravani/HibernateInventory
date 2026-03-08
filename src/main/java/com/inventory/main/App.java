package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert Products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);
        Product p3 = new Product("Keyboard", "Mechanical Keyboard", 3500, 30);
        Product p4 = new Product("Monitor", "LED Monitor", 15000, 20);
        Product p5 = new Product("Chair", "Office Chair", 7000, 15);
        Product p6 = new Product("Table", "Study Table", 9000, 5);

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);
        dao.saveProduct(p5);
        dao.saveProduct(p6);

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

        // Update
        dao.updateProduct(id1, 72000, 8);

        // Delete
        dao.deleteProduct(id2);

        // ======================
        // HQL OPERATIONS
        // ======================

        System.out.println("\n===== SORT BY PRICE ASC =====");
        dao.sortByPriceAsc();

        System.out.println("\n===== SORT BY PRICE DESC =====");
        dao.sortByPriceDesc();

        System.out.println("\n===== SORT BY QUANTITY DESC =====");
        dao.sortByQuantityDesc();

        System.out.println("\n===== FIRST 3 PRODUCTS =====");
        dao.firstThreeProducts();

        System.out.println("\n===== NEXT 3 PRODUCTS =====");
        dao.nextThreeProducts();

        System.out.println("\n===== TOTAL PRODUCTS =====");
        dao.countTotalProducts();

        System.out.println("\n===== PRODUCTS WITH QUANTITY > 0 =====");
        dao.countAvailableProducts();

        System.out.println("\n===== MIN & MAX PRICE =====");
        dao.minMaxPrice();

        System.out.println("\n===== PRODUCTS BETWEEN PRICE RANGE =====");
        dao.productsByPriceRange(1000, 20000);

        System.out.println("\n===== PRODUCTS STARTING WITH 'M' =====");
        dao.namesStartingWith("M");

        // ===== Missing Lab Tasks =====

        System.out.println("\n===== COUNT PRODUCTS GROUPED BY DESCRIPTION =====");
        dao.countProductsByDescription();

        System.out.println("\n===== GROUP BY DESCRIPTION =====");
        dao.groupByDescription();

        System.out.println("\n===== PRODUCTS ENDING WITH 'r' =====");
        dao.namesEndingWith("r");

        System.out.println("\n===== PRODUCTS CONTAINING 'top' =====");
        dao.namesContaining("top");

        System.out.println("\n===== PRODUCTS WITH NAME LENGTH 5 =====");
        dao.namesWithLength(5);
    }
}