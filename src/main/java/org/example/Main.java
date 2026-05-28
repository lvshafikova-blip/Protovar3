package org.example;

public class Main {
    public static void main(String[] args) {

        int Balance = 100;
        int replenishment = 1100;

        int bonus = 0;
        if (replenishment > 1000) {
            bonus = replenishment / 100;
        }

        int finalBalance = Balance + replenishment + bonus;

        System.out.println("Начальный баланс: " + Balance + " руб.");
        System.out.println("Сумма пополнения: " + replenishment + " руб.");
        System.out.println("Бонусные рубли: " + bonus + " руб.");
        System.out.println("Итоговый баланс: " + finalBalance + " руб.");
    }
}