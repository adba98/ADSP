package org.adsp.patterns.creational.AbstractFactory;

public class WaterPokemonFactory implements PokemonFactory {
    public BasicPokemon createBasicPokemon() {
        return new Squirtle();
    }

    public EvolvedPokemon createEvolvedPokemon() {
        return new Blastoise();
    }
}
