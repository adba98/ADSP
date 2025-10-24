package org.adsp.patterns.creational.AbstractFactory;

public class FirePokemonFactory implements PokemonFactory {
    public BasicPokemon createBasicPokemon() {
        return new Charmander();
    }

    public EvolvedPokemon createEvolvedPokemon() {
        return new Charizard();
    }
}

