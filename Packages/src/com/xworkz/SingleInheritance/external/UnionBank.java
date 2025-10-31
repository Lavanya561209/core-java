package com.xworkz.SingleInheritance.external;

import com.xworkz.SingleInheritance.internal.Bank;

    public class UnionBank extends Bank {
        public void depositMoney() {
            System.out.println("Customer deposits money into Union Bank.");
        }

        public void withdrawMoney() {
            System.out.println("Customer withdraws money from Union Bank.");
        }
    }

