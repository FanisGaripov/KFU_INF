package ru.itis.inf601.lab1_14;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        IMap map = new Map();
        map.put(0, "Hello");
        map.put(1, "World");
        map.put(0, "Hi");
        try {
            // map.remove(2);
            System.out.println(map.get(1));

        } catch (EmptyMapException | KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(map);
        System.out.println(Arrays.toString(map.keys()));
//        for (int k: map.keys()) {
//            System.out.println(k);
//        }
    }
}
