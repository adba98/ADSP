package org.adsp.patterns.creational.AbstractFactory;

public interface PokemonFactory {
    BasicPokemon createBasicPokemon();

    EvolvedPokemon createEvolvedPokemon();
}
