package org.adsp.patterns.creational.Builder;

public class Pokemon {
    private String name;
    private String type;
    private int level;
    private String specialMove;
    private boolean legendary;

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setSpecialMove(String specialMove) {
        this.specialMove = specialMove;
    }

    public void setLegendary(boolean legendary) {
        this.legendary = legendary;
    }

    @Override
    public String toString() {
        return "Pokémon: " + name +
                " | Tipo: " + type +
                " | Nivel: " + level +
                " | Ataque Especial: " + specialMove +
                " | Legendario: " + (legendary ? "Sí" : "No");
    }
}
