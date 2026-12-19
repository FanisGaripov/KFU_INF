package ru.itis.inf601.lab1_14;

public class EntryImpl implements IEntry {
    private int key;
    private String value;

    public EntryImpl(int key, String value) {
        this.key = key;
        this.value = value;
    }

    @Override
    public int getKey() {
        return key;
    }

    @Override
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "(" + key + ": " + value + ")";
    }
}
