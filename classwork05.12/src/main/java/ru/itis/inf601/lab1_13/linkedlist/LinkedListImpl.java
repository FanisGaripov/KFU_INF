package ru.itis.inf601.lab1_13.linkedlist;

public class LinkedListImpl implements ILinkedList {
    private Node first; // достаточно хранить первый элемент,
    private int size;
    public LinkedListImpl() {
        first = null;
        size = 0;
    }
    @Override
    public int size() {
        return size;
    }

    @Override
    public void add(int value) {
        Node newNode = new Node(value);
        if (first == null) {
            first = newNode;
        } else {
            Node current = first;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        size++;
    }

    @Override
    public int get(int position) {
        if (position < 0 || position >= size) {
            throw new ListIndexOutOfRangeException("Вы вышли за пределы списка! Элемента с таким индексом не существует!");
        }
        Node current = first;
        for (int i = 0; i < position; ++i) {
            current = current.getNext();
        }
        return current.getValue();
    }

    @Override
    public void add(int value, int position) {
        if (position < 0 || position > size) {
            throw new ListIndexOutOfRangeException("Вы вышли за пределы списка! Вы ничего не можете сюда добавить!");
        }
        Node newNode = new Node(value);
        if (position == 0) {
            newNode.setNext(first);
            first = newNode;
        } else {
            Node current = first;
            for (int i = 0; i < position - 1; i++) {
                current = current.getNext();
            }
            Node before = current.getNext();
            current.setNext(newNode);
            newNode.setNext(before);
        }
        size++;
    }

    @Override
    public void delete(int position) {
        if (size == 0) {
            throw new EmptyListException("Вы не можете ничего удалить из пустого списка!");
        }
        if (position < 0 || position >= size) {
            throw new ListIndexOutOfRangeException("Вы вышли за пределы списка! Вы ничего не можете отсюда удалить!");
        }
        if (position == 0) {
            first = first.getNext();
        } else {
            Node current = first;
            for (int i = 0; i < position - 1; i++) {
                current = current.getNext();
            }
            Node before = current.getNext();
            current.setNext(before.getNext());
        }
        size--;
    }

    @Override
    public int pop() {
        int value;
        if (size == 0) {
            throw new EmptyListException("Операция невозможна, список пустой");
        }
        if (first.getNext() == null) {
            value = first.getValue();
            first = null;
        } else {
            Node current = first;
            while (current.getNext().getNext() != null) {
                current = current.getNext();
            }
            value = current.getNext().getValue();
            current.setNext(null);
        }
        size--;
        return value;
    }

    @Override
    public String toString() {
        String res = "";
        Node current = first;
        for (int i = 0; i < size; ++i) {
            res = res + current.getValue();
            current = current.getNext();
        }
        return res;
    }
}
