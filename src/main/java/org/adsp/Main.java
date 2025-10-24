package org.adsp;

import org.adsp.patterns.creational.AbstractFactory.*;

public class Main {
    private final BasicPokemon basic;
    private final EvolvedPokemon evolved;

    public Main(PokemonFactory factory) {
        basic = factory.createBasicPokemon();
        evolved = factory.createEvolvedPokemon();
    }

    public void play() {
        basic.attack();
        evolved.specialAttack();
    }

    public static void main(String[] args) {
        PokemonFactory fireFactory = new FirePokemonFactory();
        PokemonFactory waterFactory = new WaterPokemonFactory();

        System.out.println("🔥 Fire Pokémon Team:");
        Main fireTeam = new Main(fireFactory);
        fireTeam.play();

        System.out.println("\n💧 Water Pokémon Team:");
        Main waterTeam = new Main(waterFactory);
        waterTeam.play();
    }
}