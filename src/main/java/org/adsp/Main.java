package org.adsp;

import org.adsp.patterns.creational.Prototype.Pokemon;

public class Main {

    public static void main(String[] args) {
        Pokemon mew = new Pokemon("Mew", "Psychic", "Transform");
        System.out.println("Original (initial): " + mew.getName() + " - " + mew.getStats().getPower());

        Pokemon mewtwo = mew.clone();
        mewtwo.setName("Mewtwo");
        mewtwo.getStats().setPower("Psystrike");

        System.out.println("Clone (after modification): " + mewtwo.getName() + " - " + mewtwo.getStats().getPower());
        System.out.println("Original (after clone modified): " + mew.getName() + " - " + mew.getStats().getPower());
    }
}