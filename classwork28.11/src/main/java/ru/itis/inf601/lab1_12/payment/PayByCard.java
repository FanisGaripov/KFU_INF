package ru.itis.inf601.lab1_12.payment;

public class PayByCard implements IPaymentSystem {
    private String cardNumber;
    public PayByCard(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    @Override
    public void pay(int sum, String account) {
        System.out.println(
                "Осуществлён платеж в размере:  " + sum + " руб. С карты: "
                + cardNumber + " на счёт: " + account
        );
    }
}
