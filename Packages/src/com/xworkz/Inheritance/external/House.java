package com.xworkz.Inheritance.external;

import com.xworkz.Inheritance.internal.Apartment;

    public class House extends Apartment {
        public void cleanHouse() {
            System.out.println("Cleaning the house daily.");
        }

        public void decorateHouse() {
            System.out.println("Decorating the house with plants and lights.");
        }
    }

