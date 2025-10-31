package com.xworkz.SingleInheritance.runner;
import com.xworkz.SingleInheritance.internal.Bank;
import com.xworkz.SingleInheritance.external.UnionBank;


public class MainRunner {
        public static void main(String[] args) {

            Bank bank = new Bank();
            bank.openAccount();
            bank.provideLoan();

            UnionBank union = new UnionBank();
            union.depositMoney();
            union.withdrawMoney();

            Bank ref = new UnionBank();
            ref.openAccount();
            ref.provideLoan();

            UnionBank union1 = (UnionBank) ref;
            union1.depositMoney();
            union1.withdrawMoney();
            union1.openAccount();
            union1.provideLoan();
        }

}
