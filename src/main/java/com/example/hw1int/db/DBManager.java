package com.example.hw1int.db;

import com.example.hw1int.entity.Product;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class DBManager {

    private static int nextId = 7;

    @Getter
    private static List<Product> products = new ArrayList<>();

    static {
        // Инициализация тестовыми данными
        products.add(new Product(1L, "Mac Book Pro", "8 GB RAM", "256 GB SSD", "Intel Core i7", 1199.99, "GOOD CAR"));
        products.add(new Product(2L, "Mac Book Pro", "16 GB RAM", "500 GB SSD", "Apple M1", 1499.99, "GOOD CAR"));
        products.add(new Product(3L, "Mac Book Pro", "16 GB RAM", "1 TB SSD", "Apple M1", 1799.99, "GOOD CAR"));
        products.add(new Product(4L, "ASUS Tuf Gaming", "16 GB RAM", "500 GB SSD", "Intel Core i7", 1299.99, "GOOD CAR"));
        products.add(new Product(5L, "HP ProBook", "8 GB RAM", "500 GB SSD", "Intel Core i5", 999.99, "GOOD CAR"));
        products.add(new Product(6L, "Lenovo Legion", "32 GB RAM", "512 GB SSD", "Intel Core i7", 1399.99, "GOOD CAR"));
    }

    // Получить все продукты
    public static List<Product> getAllProducts() {
        return products;
    }

    // Добавить продукт
    public static void addProduct(Product product) {
        product.setId((long) nextId);
        nextId++;
        products.add(product);
    }

    // Найти продукт по ID
    public static Product getProductById(Long id) {
        return products.stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // Обновить продукт
    public static void updateProduct(Product updatedProduct) {
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId().equals(updatedProduct.getId())) {
                products.set(i, updatedProduct);
                break;
            }
        }
    }

    // Удалить продукт по ID
    public static void deleteProductById(Long id) {
        products.removeIf(product -> product.getId().equals(id));
    }
}