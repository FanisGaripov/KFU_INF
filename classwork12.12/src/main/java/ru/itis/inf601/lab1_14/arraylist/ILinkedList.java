package ru.itis.inf601.lab1_14.arraylist;

public interface ILinkedList {
    int size();
    void add(int value); // append
    int get(int position); // получение по индексу current[position]
    void add(int value, int position); // insert
    void delete(int position); // delete
    int pop() throws EmptyListException; // вернуть последний элемент и удалить его
    default void push(int value) { // дублирует add, для симуляции стека
        add(value);
    }
}
