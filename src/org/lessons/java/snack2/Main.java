package org.lessons.java.snack2;

public class Main {
    public static void main(String[] args) {
        ContoBancario conto = new ContoBancario(1234);

        System.out.println(conto.getSaldo());
        conto.prelievo(1000);
        System.out.println(conto.getSaldo());

        conto.deposito(1500);
        System.out.println(conto.getSaldo());
        conto.prelievo(1000);
        System.out.println(conto.getSaldo());

        conto.deposito(-1500);
        System.out.println(conto.getSaldo());

        conto.prelievo(3000);
        System.out.println(conto.getSaldo());

    }
}
