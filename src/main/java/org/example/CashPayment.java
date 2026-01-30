package org.example;

import java.util.Spliterators;

public class CashPayment extends Payment {
    public void pay() {
        System.out.println("Оплата наличкой");
    }

    @Override
    double getFee() {
        return 0.03;
    }
}
