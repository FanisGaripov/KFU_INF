package ru.itis.inf601.lab1_12.payment;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите сумму платежа: ");
        int sum = sc.nextInt();
        sc.nextLine();
        System.out.println("Введите аккаунт: ");
        String account = sc.nextLine();

        IPaymentSystem paymentSystem = null;
        System.out.println("Введите способ платежа (1 - карта, 2 - QR-code)");
        byte paymentSelect = sc.nextByte();
        sc.nextLine();
        if (paymentSelect == 1) {
            System.out.println("Введите номер карты: ");
            String card = sc.nextLine();
            paymentSystem = new PayByCard(card);
        }
        else if (paymentSelect == 2) {
            System.out.println("Введите номер телефона: ");
            String phoneNumber = sc.nextLine();
            System.out.println("Введите название банка: ");
            String bankName = sc.nextLine();
            paymentSystem = new PayByQRCode(phoneNumber, bankName);
        }

        PaymentService paymentService = new PaymentService(paymentSystem);
        paymentService.paySum(sum, account);
    }
}
