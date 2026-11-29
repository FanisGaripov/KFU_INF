package ru.itis.inf601.lab1_12.linkedlist;

public class LinkedListImpl implements ILinkedList {
    private Node first; // достаточно хранить первый элемент,
    // ведь от него можно найти по ссылкам все остальные
    public LinkedListImpl(Node first) {
        this.first = first;
    }
    public int size() {
        int cnt = 0;
        Node current = first;
        while (current != null) {
            cnt++;
            current = current.getNext();
        }
        return cnt;
    }

    @Override
    public void add(int value) {
        Node current = first;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        Node newNode = new Node(value);
        current.setNext(newNode);
    }

    @Override
    public int get(int position) {
        int index = 0;
        Node current = first;
        while (index != position) {
            current = current.getNext();
            index++;
        }
        return current.getValue();
    }

    @Override
    public void add(int value, int position) {
        int index = 0;
        Node current = first;
        while (index + 1 != position) {
            current = current.getNext();
            index++;
        }
        Node newNode = new Node(value);
        Node before = current.getNext();
        current.setNext(newNode);
        newNode.setNext(before);
    }

    @Override
    public void delete(int position) {
        int index = 0;
        Node current = first;
        while (index + 1 != position) {
            current = current.getNext();
            index++;
        }
        Node before = current.getNext();
        current.setNext(before.getNext());
    }

    @Override
    public int pop() {
        Node current = first;
        while (current.getNext().getNext() != null) {
            current = current.getNext();
        }
        int value = current.getNext().getValue();
        current.setNext(null);
        return value;
    }
}
