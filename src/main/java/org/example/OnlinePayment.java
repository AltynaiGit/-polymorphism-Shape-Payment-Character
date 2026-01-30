package org.example;

public class OnlinePayment extends Payment{
    @Override
    public void pay() {
        System.out.println("Оплата онлайн картой");
    }

    @Override
    double getFee() {
        return 0.01;
    }
}
