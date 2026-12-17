package org.skypro.skyshop;

import java.util.List;
import java.util.Set;

import org.skypro.skyshop.article.Article;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.engine.BestResultNotFound;
import org.skypro.skyshop.engine.SearchEngine;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.FixPriceProduct;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.search.Searchable;

public class App {
    public static void main(String[] args) {

        Product bread = new SimpleProduct("Хлеб", 50);
        Product milk = new SimpleProduct("Молоко", 80);
        Product cheese = new DiscountedProduct("Сыр", 200, 20);
        Product meat = new FixPriceProduct("Мясо");
        Product fish = new DiscountedProduct("Рыба", 250, 10);
        Product bread2 = new SimpleProduct("Хлеб", 60);

        ProductBasket basket = new ProductBasket();
        basket.addProduct(bread);
        basket.addProduct(milk);
        basket.addProduct(cheese);
        basket.addProduct(meat);
        basket.addProduct(fish);
        basket.addProduct(bread2);

        System.out.println("~ Содержимое корзины ~");
        basket.printBasket();

        System.out.println("~ Удаление существующего продукта 'Хлеб' ~");
        List<Product> removed = basket.removeProductsByName("Хлеб");
        System.out.println("Удалённые продукты:");
        for (Product p : removed) {
            System.out.println("  " + p);
        }
        System.out.println("Корзина после удаления:");
        basket.printBasket();

        System.out.println("~ Удаление несуществующего продукта 'Кефир' ~");
        List<Product> removedEmpty = basket.removeProductsByName("Кефир");
        if (removedEmpty.isEmpty()) {
            System.out.println("Список пуст");
        }
        System.out.println("Корзина после попытки удаления:");
        basket.printBasket();

        System.out.println("~ Проверка невалидных данных ~");
        try {
            new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка названия: " + e.getMessage());
        }
        try {
            new SimpleProduct("Кефир", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка цены: " + e.getMessage());
        }
        try {
            new DiscountedProduct("Йогурт", 100, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка скидки: " + e.getMessage());
        }

        Article article1 = new Article(
                "Польза хлеба",
                "Хлеб — источник углеводов и витаминов группы B. Хлеб полезен.");
        Article article2 = new Article(
                "Молочные продукты",
                "Молоко и сыр содержат кальций, необходимый для костей.");
        Article article3 = new Article(
                "Рыба и омега-3",
                "Рыба богата омега-3 жирными кислотами, полезными для сердца. Рыба полезна.");

        SearchEngine engine = new SearchEngine();
        engine.add(bread);
        engine.add(milk);
        engine.add(cheese);
        engine.add(meat);
        engine.add(fish);
        engine.add(bread2);
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        System.out.println("~ Поиск: 'Хлеб' ~");
        printResults(engine.search("Хлеб"));

        System.out.println("~ Поиск: 'полезн' ~");
        printResults(engine.search("полезн"));

        System.out.println("~ Поиск: 'несуществующий' ~");
        printResults(engine.search("несуществующий"));

        System.out.println("~ Лучший результат для 'полезн' ~");
        try {
            Searchable best = engine.findBestMatch("полезн");
            System.out.println(best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("~ Лучший результат для 'несуществующий' ~");
        try {
            Searchable best = engine.findBestMatch("несуществующий");
            System.out.println(best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printResults(Set<Searchable> results) {
        if (results.isEmpty()) {
            System.out.println("Ничего не найдено");
            return;
        }
        for (Searchable result : results) {
            System.out.println(result.getStringRepresentation());
        }
    }
}