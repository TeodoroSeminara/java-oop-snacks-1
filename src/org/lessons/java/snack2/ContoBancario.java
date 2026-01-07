package org.lessons.java.snack2;

import java.util.Random;

public class ContoBancario {
    private int numeroConto;
    private int saldo;

    public ContoBancario(int numeroConto){
        this.numeroConto = numeroConto;
        saldo = 0;
    }

    public int getNumeroConto(){
        return numeroConto;
    }

    public void setNumeroConto(int numeroConto){
        this.numeroConto = numeroConto;
    }

    public int getSaldo(){
        return saldo;
    }

//      Correzione
//    private void setSaldo(){
//        this.saldo = saldo;
//    }

    public void deposito(int sommaDaDepositare){
        if (sommaDaDepositare > 0){
            saldo += sommaDaDepositare;
            System.out.println("Hai depositato " + sommaDaDepositare);
        } else {
            System.out.println("Il numero non può essere negativo ");
        }

    }

    public void prelievo(int sommaDaPrelevare){

        if (saldo <= 0){
            System.out.println("Non hai fondi da prelevare");
        } else if ((saldo - sommaDaPrelevare) < 0){
            System.out.println("Non hai sufficienti soldi per poter fare questo prelievo");
        } else {
            saldo -= sommaDaPrelevare;
        }
    }


}
