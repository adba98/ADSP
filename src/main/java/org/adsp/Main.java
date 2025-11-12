package org.adsp;

import org.adsp.patterns.creational.Prototype.Pokemon;

public class Main {

    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", "Electric", "Thunderbolt");
        System.out.println("Original (initial): " + pikachu.getName() + " - " + pikachu.getStats().getPower());

        Pokemon dittoCopy = pikachu.clone();
        System.out.println("Clone (before change): " + dittoCopy.getName() + " - " + dittoCopy.getStats().getPower());

        dittoCopy.setName("Ditto-Pikachu");
        dittoCopy.getStats().setPower("Quick Attack");

        System.out.println("Clone (after change): " + dittoCopy.getName() + " - " + dittoCopy.getStats().getPower());
        System.out.println("Original (after clone modified): " + pikachu.getName() + " - " + pikachu.getStats().getPower());
    }
}