package org.adsp.patterns.creational.Factory;

public class PokemonFactory {
    public Pokemon getPokemon(String type) {
        switch (type.toLowerCase()) {
            case "fire":
                return new FirePokemon();
            case "water":
                return new WaterPokemon();
            case "electric":
                return new ElectricPokemon();
            default:
                return null;
        }
    }
}
