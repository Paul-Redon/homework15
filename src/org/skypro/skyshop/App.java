package org.skypro.skyshop;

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

        ProductBasket basket = new ProductBasket();
        basket.addProduct(bread);
        basket.addProduct(milk);
        basket.addProduct(cheese);
        basket.addProduct(meat);
        basket.addProduct(fish);

        System.out.println("~ Содержимое корзины ~");
        basket.printBasket();

        System.out.println("~ Проверка невалидных данных ~");

        try {
            new SimpleProduct("", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка названия: " + e.getMessage());
        }

        try {
            new SimpleProduct("   ", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка названия (пробелы): " + e.getMessage());
        }

        try {
            new SimpleProduct(null, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка названия (null): " + e.getMessage());
        }

        try {
            new SimpleProduct("Кефир", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка цены: " + e.getMessage());
        }

        try {
            new SimpleProduct("Кефир", -10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка цены (отрицательная): " + e.getMessage());
        }

        try {
            new DiscountedProduct("Йогурт", 0, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка базовой цены: " + e.getMessage());
        }

        try {
            new DiscountedProduct("Йогурт", 100, -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка скидки (меньше 0): " + e.getMessage());
        }

        try {
            new DiscountedProduct("Йогурт", 100, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка скидки (больше 100): " + e.getMessage());
        }

        Article article1 = new Article(
                "Польза хлеба",
                "Хлеб — источник углеводов и витаминов группы B. Хлеб полезен."
        );
        Article article2 = new Article(
                "Молочные продукты",
                "Молоко и сыр содержат кальций, необходимый для костей."
        );
        Article article3 = new Article(
                "Рыба и омега-3",
                "Рыба богата омега-3 жирными кислотами, полезными для сердца. Рыба полезна."
        );

        SearchEngine engine = new SearchEngine(20);
        engine.add(bread);
        engine.add(milk);
        engine.add(cheese);
        engine.add(meat);
        engine.add(fish);
        engine.add(article1);
        engine.add(article2);
        engine.add(article3);

        System.out.println("~ Поиск: 'Хлеб' ~");
        printResults(engine.search("Хлеб"));

        System.out.println("~ Лучший результат для 'Хлеб' ~");
        try {
            Searchable best = engine.findBestMatch("Хлеб");
            System.out.println(best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("~ Лучший результат для 'Рыба' ~");
        try {
            Searchable best = engine.findBestMatch("Рыба");
            System.out.println(best.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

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

    private static void printResults(Searchable[] results) {
        boolean found = false;
        for (Searchable result : results) {
            if (result != null) {
                System.out.println(result.getStringRepresentation());
                found = true;
            }
        }
        if (!found) {
            System.out.println("Ничего не найдено");
        }
    }
}