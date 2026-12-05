package ru.itis.inf601.lab1_13;

import ru.itis.inf601.lab1_13.linkedlist.ILinkedList;
import ru.itis.inf601.lab1_13.linkedlist.LinkedListImpl;

public class TestThrowException {
    public static void main(String[] args) {
        ILinkedList list = new LinkedListImpl();
        System.out.println("1.Тестируем pop из пустого списка");
        try {
            list.pop();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        System.out.println("2.Тестируем удаление из пустого списка");
        try {
            list.delete(0);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        for (int i = 1; i < 11; ++i) {
            list.add(i); // 1, 2, 3, ..., 10
        }

        System.out.println("3.Пытаемся получить элемент с несуществующим индексом(полож/отриц)");
        try {
            list.get(10);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        try {
            list.get(-1);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        System.out.println("4.Пытаемся добавить число 100 на 11 и -1 позиции");
        try {
            list.add(100, 11);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        try {
            list.add(100, -1);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();

        System.out.println("5.Тестируем удаление с несуществующих позиций(полож/отриц)");
        try {
            list.delete(10);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        try {
            list.delete(-1);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();


        System.out.println("Все ещё работает!");
    }
}
