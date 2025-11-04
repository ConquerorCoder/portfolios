package com.pluralsight.FixedAsset;

import com.pluralsight.finance.BankAccount;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FinanceApplication {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount("Chase", "300a", 300);
        a1.deposit(100);
        Portfolio p = new Portfolio();
        p.addAsset(a1);
        //a1.getValue();
        System.out.println(a1.getValue());

        House b1 = new House("Christian Home", 300000,200);
        p.addAsset(b1);
        p.getValue();
        System.out.println(p.getValue());
    }
}