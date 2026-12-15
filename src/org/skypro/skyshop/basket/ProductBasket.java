package org.skypro.skyshop.basket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.skypro.skyshop.product.Product;

public class ProductBasket {

    private final Map<String, List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Продукт не может быть null");
        }
        products.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    public List<Product> removeProductsByName(String name) {
        if (name == null) {
            return new ArrayList<>();
        }
        List<Product> removed = products.remove(name);
        return removed == null ? new ArrayList<>() : removed;
    }

    public int getTotalPrice() {
        int total = 0;
        for (List<Product> list : products.values()) {
            for (Product product : list) {
                total += product.getPrice();
            }
        }
        return total;
    }

    public int countSpecialProducts() {
        int count = 0;
        for (List<Product> list : products.values()) {
            for (Product product : list) {
                if (product.isSpecial()) {
                    count++;
                }
            }
        }
        return count;
    }

    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        for (List<Product> list : products.values()) {
            for (Product product : list) {
                System.out.println(product);
            }
        }
        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + countSpecialProducts());
    }

    public boolean containsProductByName(String name) {
        return name != null && products.containsKey(name);
    }

    public void clear() {
        products.clear();
    }
}