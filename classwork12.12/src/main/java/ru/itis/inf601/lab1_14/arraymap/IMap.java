package ru.itis.inf601.lab1_14.arraymap;

import ru.itis.inf601.lab1_14.EmptyMapException;
import ru.itis.inf601.lab1_14.KeyNotFoundException;

public interface IMap {
    void put(int key, String value);
    String get(int key) throws EmptyMapException, KeyNotFoundException;
    int size();
    String remove(int key) throws EmptyMapException, KeyNotFoundException;;
    int[] keys();
    String[] values();
}
