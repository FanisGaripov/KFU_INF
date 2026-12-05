package ru.itis.inf601.lab1_13;
import java.lang.ArithmeticException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class TestInputException {
    public static void main(String[] args) {
        System.out.println("Деление двух целых чисел");
        boolean goodInput = false;
        while (!goodInput) {
            try { // блок в котором пытаемся выполнить критический(имеет потенциальные проблемы) код
                Scanner sc = new Scanner(System.in);
                System.out.println("Введите 2 целых числа:");
                int a = sc.nextInt();
                int b = sc.nextInt();
                System.out.println("результат деления a/b = " + (a / b));
                goodInput = true;
            } catch (InputMismatchException e) { // блок перехвата ошибки (исключения)
                System.out.println("Не смогли опознать числа, повторите ввод");
            } catch (ArithmeticException e) {
                System.out.println("Деление на ноль!");
            }
        }
    }
}
