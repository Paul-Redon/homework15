package org.skypro.skyshop.engine;

public class BestResultNotFound extends Exception {

    public BestResultNotFound(String search) {
        super("Не найдено ни одного подходящего объекта для поискового запроса: '" + search + "'");
    }
}