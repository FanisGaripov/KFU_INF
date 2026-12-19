package ru.itis.inf601.lab1_14.arraymap;

import ru.itis.inf601.lab1_14.*;
import ru.itis.inf601.lab1_14.arraymap.IMap;

public class Map implements IMap {
    private EntryImpl[] array = new EntryImpl[10];
    private int size = 0;

    @Override
    public void put(int key, String value) {
        for (int i = 0; i < size; ++i) {
            if (array[i].getKey() == key) {
                array[i] = new EntryImpl(key, value);
                return;
            }
        }
        if (size == array.length) {
            EntryImpl[] newArray = new EntryImpl[size * 2];
            for (int i = 0; i < size; ++i) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
        array[size] = new EntryImpl(key, value);
        size++;
    }

    @Override
    public String get(int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Список пустой!");
        }
        for (int i = 0; i < size; ++i) {
            if (array[i].getKey() == key) {
                return array[i].getValue();
            }
        }
        throw new KeyNotFoundException("Элемент с таким ключом не найден!");
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String remove(int key) throws EmptyMapException, KeyNotFoundException{
        if (size == 0) {
            throw new EmptyMapException("Список пустой!");
        }
        for (int i = 0; i < size; ++i) {
            if (array[i].getKey() == key) {
                String removed = array[i].getValue();
                array[i] = null;
                for (int j = i; j < size - 1; ++j) {
                    array[j] = array[j + 1];
                }
                size--;
                return removed;
            }
        }
        throw new KeyNotFoundException("Элемент с таким ключом не найден!");
    }

    @Override
    public int[] keys() {
        int[] result = new int[size];
        for (int i = 0; i < size; ++i) {
            result[i] = array[i].getKey();
        }
        return result;
    }

    @Override
    public String[] values() {
        String[] result = new String[size];
        for (int i = 0; i < size; ++i) {
            result[i] = array[i].getValue();
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "";
        for (int i = 0; i < size - 1; ++i) {
            result = result + array[i] + ", ";
        }
        if (size > 0) {
            result += array[size - 1];
        }
        return result;
    }
}
