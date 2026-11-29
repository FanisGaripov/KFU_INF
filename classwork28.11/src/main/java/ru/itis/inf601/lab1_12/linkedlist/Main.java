package ru.itis.inf601.lab1_12.linkedlist;

public class Main {
    public static void main(String[] args) {
//        Node node1 = new Node(1);
//        Node node2 = new Node(2);
//        node1.setNext(node2);
//        Node node3 = new Node(3);
//        node2.setNext(node3);
//        Node node4 = new Node(4);
//        node3.setNext(node4);
//        System.out.println(node1);
//        System.out.println(node1.getNext());
//        System.out.println(node1.getNext().getNext());
//        System.out.println(node1.getNext().getNext().getNext());
//        System.out.println();
//
//        Node current = node1;
//        for (int i = 0; i < 4; i++) {
//            System.out.println(current);
//            // переход к следующему элементу
//            current = current.getNext();
//        }
//
//        // Добавление в конец
//        // 1. ищем последний элемент
//        // 2. создаем новый элемент
//        // 3. создаем ссылку в последнем элементе на вновь созданный
//        current = node1;
//        while (current.getNext() != null) {
//            current = current.getNext();
//        }
//        Node newNode = new Node(5);
//        current.setNext(newNode);
//        System.out.println();
//
//        current = node1;
//        while (current != null) {
//            System.out.println(current);
//            current = current.getNext();
//        }
        Node node1 = new Node(1);
        LinkedListImpl list = new LinkedListImpl(node1);
        // добавляем в список числа от 2 до 10
        for (int i = 2; i < 11; ++i) {
            list.add(i);
        }

        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        System.out.println("Длина списка = " + list.size());

        System.out.println("6 элемент в списке = " + list.get(6));

        int lastEl = list.pop();
        System.out.println("Метод pop = " + lastEl);
        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        list.add(90, 2);
        System.out.println("Добавили число 90, на 2 позицию:");
        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        list.delete(8);
        System.out.println("Удалил 8 элемент:");
        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();

        System.out.println("Пуш тоже работает:");
        list.push(10000);
        for (int i = 0; i < list.size(); ++i) {
            System.out.print(list.get(i) + " ");
        }

    }
}
