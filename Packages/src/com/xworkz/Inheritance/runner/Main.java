package com.xworkz.Inheritance.runner;

import com.xworkz.Inheritance.external.House;
import com.xworkz.Inheritance.internal.Apartment;

public class Main {
    public static void main(String[] args) {

        Apartment apartment = new Apartment();
        apartment.openMainGate();
        apartment.provideSecurity();

        House house = new House();
        house.cleanHouse();
        house.decorateHouse();

        Apartment ref = new House();
        ref.openMainGate();
        ref.provideSecurity();

        House houseRef = (House) ref;
        houseRef.cleanHouse();
        houseRef.decorateHouse();
        houseRef.openMainGate();
        houseRef.provideSecurity();
    }
}