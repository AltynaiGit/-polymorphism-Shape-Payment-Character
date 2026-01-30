package org.example;

public class Main {
    public static void main(String[] args){
    Payment[] Payment = new Payment[]{
            new CashPayment(),
            new CardPayment(),
            new OnlinePayment(),
    };
    for (Payment payment : Payment){
        payment.pay();
        System.out.println("Комиссия: " + payment.getFee() + "%");
        System.out.println();
    }
    }
}
