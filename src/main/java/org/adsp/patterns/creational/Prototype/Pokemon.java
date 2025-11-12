package org.adsp.patterns.creational.Prototype;

public class Pokemon implements Cloneable {
    private String name;
    private String type;
    private final Stats stats;

    public Pokemon(String name, String type, String power) {
        this.name = name;
        this.type = type;
        this.stats = new Stats(power);
    }

    public Stats getStats() {
        return stats;
    }

    public String getName() {
        return name;
    }

    public void setName(String s) {
        name = s;
    }

    @Override
    public Pokemon clone() {
        try {
            return (Pokemon) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}
