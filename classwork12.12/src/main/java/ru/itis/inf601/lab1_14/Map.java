package ru.itis.inf601.lab1_14;

public class Map implements IMap {
    private int size = 0;
    private Node first;

    @Override
    public void put(int key, String value) {
        Node current = first;
        Node last = null;
        if (size == 0) {
            first = new Node(new EntryImpl(key, value));
            size++;
            return;
        }
        while (current != null) {
            last = current;
            if (current.getPair().getKey() == key) {
                current.setPair(new EntryImpl(key, value));
                return;
            }
            current = current.getNext();
        }
        last.setNext(new Node(new EntryImpl(key, value)));
        size++;
    }

    @Override
    public String get(int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Список пустой!");
        }
        Node current = first;
        while (current != null) {
            if (current.getPair().getKey() == key) {
                return current.getPair().getValue();
            }
            current = current.getNext();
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
        Node current = first;
        Node previous = null;
        if (current.getNext().getPair().getKey() == key) {
            first = current.getNext();
            size--;
            return current.getPair().getValue();
        }
        while (current != null) {
            if (current.getPair().getKey() == key) {
                String removed = current.getPair().getValue();
                previous.setNext(current.getNext());
                size--;
                return removed;
            }
            previous = current;
            current = current.getNext();
        }
        throw new KeyNotFoundException("Элемент с таким ключом не найден!");
    }

    @Override
    public int[] keys() {
        int[] result = new int[size];
        Node current = first;
        int index = 0;
        while (current != null) {
            result[index++] = current.getPair().getKey();
            current = current.getNext();
        }
        return result;
    }

    @Override
    public String[] values() {
        String[] result = new String[size];
        Node current = first;
        int index = 0;
        while (current != null) {
            result[index++] = current.getPair().getValue();
            current = current.getNext();
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "";
        Node current = first;
        while (current.getNext() != null) {
            result = result + current.getPair() + ", ";
            current = current.getNext();
        }
        result = result + current.getPair();
        return result;
    }
}
