package com.xworkz.Package.runner;
import com.xworkz.Package.internal.Bird;
import com.xworkz.Package.external.Parrot;

public class Main {
    public static void main(String[] args) {
                Bird bird = new Bird();
                bird.fly();
                bird.sing();

                Parrot parrot = new Parrot();
                parrot.talk();
                parrot.eatFruits();

                Bird b = new Parrot();
                b.fly();
                b.sing();

                Parrot parrot1 = (Parrot) b;
                parrot1.talk();
                parrot1.eatFruits();
                parrot1.fly();
                parrot1.sing();
    }
}
