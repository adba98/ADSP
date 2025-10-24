package org.adsp.patterns.creational.Builder;

public interface PokemonBuilder {

    void buildName();

    void buildType();

    void buildLevel();

    void buildSpecialMove();

    void buildLegendary();

    Pokemon getPokemon();
}
