package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // ========================
    // SKILL 2 : CRUD OPERATIONS
    // ========================

    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(product);

        tx.commit();
        session.close();
    }

    public Product getProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, id);

        session.close();
        return product;
    }

    public void updateProduct(int id, double price, int quantity) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            product.setPrice(price);
            product.setQuantity(quantity);
            session.update(product);
        }

        tx.commit();
        session.close();
    }

    public void deleteProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            session.delete(product);
        }

        tx.commit();
        session.close();
    }

    // ========================
    // SKILL 3 : HQL OPERATIONS
    // ========================

    // 1. Sort by price ascending
    public void sortByPriceAsc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product order by price asc";
        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price (ASC):");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 2. Sort by price descending
    public void sortByPriceDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product order by price desc";
        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by price (DESC):");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 3. Sort by quantity descending
    public void sortByQuantityDesc() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product order by quantity desc";
        Query<Product> query = session.createQuery(hql, Product.class);

        List<Product> products = query.list();

        System.out.println("Products sorted by quantity (DESC):");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 4. First 3 products
    public void firstThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("from Product", Product.class);
        query.setFirstResult(0);
        query.setMaxResults(3);

        List<Product> products = query.list();

        System.out.println("First 3 products:");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 5. Next 3 products
    public void nextThreeProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> query = session.createQuery("from Product", Product.class);
        query.setFirstResult(3);
        query.setMaxResults(3);

        List<Product> products = query.list();

        System.out.println("Next 3 products:");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 6a. Count total products
    public void countTotalProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "select count(p) from Product p";
        Long count = session.createQuery(hql, Long.class).uniqueResult();

        System.out.println("Total Products: " + count);

        session.close();
    }

    // 6b. Count products where quantity > 0
    public void countAvailableProducts() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "select count(p) from Product p where quantity > 0";
        Long count = session.createQuery(hql, Long.class).uniqueResult();

        System.out.println("Products with quantity > 0: " + count);

        session.close();
    }

    // 6c. Count products grouped by description
    public void countProductsByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "select description, count(*) from Product group by description";
        Query<Object[]> query = session.createQuery(hql, Object[].class);
        List<Object[]> results = query.list();

        System.out.println("Count products grouped by description:");
        for (Object[] row : results) {
            System.out.println("Description: " + row[0] + " | Count: " + row[1]);
        }

        session.close();
    }

    // 6d. Minimum and maximum price
    public void minMaxPrice() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "select min(price), max(price) from Product";
        Object[] result = session.createQuery(hql, Object[].class).uniqueResult();

        System.out.println("Minimum Price: " + result[0]);
        System.out.println("Maximum Price: " + result[1]);

        session.close();
    }

    // 7. Group by description
    public void groupByDescription() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "select description from Product group by description";
        Query<String> query = session.createQuery(hql, String.class);
        List<String> descriptions = query.list();

        System.out.println("Grouped descriptions:");
        for (String d : descriptions) {
            System.out.println(d);
        }

        session.close();
    }

    // 8. Filter by price range
    public void productsByPriceRange(double min, double max) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product where price between :min and :max";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("min", min);
        query.setParameter("max", max);

        List<Product> products = query.list();

        System.out.println("Products between price range:");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 9a. Names starting with certain letters
    public void namesStartingWith(String letter) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product where name like :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", letter + "%");

        List<Product> products = query.list();

        System.out.println("Products starting with " + letter + ":");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 9b. Names ending with certain letters
    public void namesEndingWith(String letter) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product where name like :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", "%" + letter);

        List<Product> products = query.list();

        System.out.println("Products ending with " + letter + ":");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 9c. Names containing substring
    public void namesContaining(String text) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product where name like :pattern";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("pattern", "%" + text + "%");

        List<Product> products = query.list();

        System.out.println("Products containing " + text + ":");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }

    // 9d. Names with exact character length
    public void namesWithLength(int len) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        String hql = "from Product where length(name) = :len";
        Query<Product> query = session.createQuery(hql, Product.class);
        query.setParameter("len", len);

        List<Product> products = query.list();

        System.out.println("Products with name length " + len + ":");
        for (Product p : products) {
            System.out.println(p);
        }

        session.close();
    }
}