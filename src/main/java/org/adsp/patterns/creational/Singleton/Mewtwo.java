package org.adsp.patterns.creational.Singleton;

public class Mewtwo {
    private static Mewtwo instance;

    private Mewtwo() {
        System.out.println("¡Un Mewtwo ha aparecido!");
    }

    public static Mewtwo getInstance() {
        if (instance == null) {
            instance = new Mewtwo();
        }
        return instance;
    }

    public void attack() {
        System.out.println("Mewtwo usa Psíquico 💥");
    }
}
