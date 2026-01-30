package org.example;

public class CardPayment extends Payment {
    @Override
    public void pay() {
        System.out.println("Оплата картой");
    }

    @Override
    double getFee() {
        return 0.06;
    }
}
