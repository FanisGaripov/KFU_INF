package ru.itis.inf601.lab1_14.arraymap;
import ru.itis.inf601.lab1_14.EmptyMapException;
import ru.itis.inf601.lab1_14.KeyNotFoundException;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        IMap map = new Map();
        map.put(0, "Hello");
        map.put(1, "World");
        map.put(2, "Fanis");
        map.put(3, "Kazan");
        map.put(4, "Moscow");
        map.put(5, "Saint-Petersburg");
        map.put(6, "Novgorod");
        map.put(7, "Saratov");
        map.put(8, "Krasnodar");
        map.put(9, "Irkutsk");
        map.put(10, "Rybnaya Sloboda");
        map.put(11, "Zangar-Kul");
        map.put(0, "Hi"); // перезапись
        try {
            map.remove(2); // удаление
        } catch (EmptyMapException | KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }

        try {
            map.get(12); // получить несуществующий
        } catch (EmptyMapException | KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(map); // метод toString
        System.out.println(Arrays.toString(map.keys())); // все ключи
        System.out.println(Arrays.toString(map.values())); // все значения
//        for (int k: map.keys()) {
//            System.out.println(k);
//        }


    }
}
