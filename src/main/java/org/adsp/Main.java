package org.adsp;

import org.adsp.patterns.creational.Singleton.Mewtwo;

public class Main {
    public static void main(String[] args) {
        Mewtwo trainer1Mewtwo = Mewtwo.getInstance();
        trainer1Mewtwo.attack();

        Mewtwo trainer2Mewtwo = Mewtwo.getInstance();
        trainer2Mewtwo.attack();

        System.out.println(trainer1Mewtwo == trainer2Mewtwo);
    }
}