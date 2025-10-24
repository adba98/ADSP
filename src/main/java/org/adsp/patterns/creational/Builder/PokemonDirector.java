package org.adsp.patterns.creational.Builder;

public class PokemonDirector {
    private PokemonBuilder builder;

    public void setBuilder(PokemonBuilder builder) {
        this.builder = builder;
    }

    public Pokemon buildPokemon() {
        builder.buildName();
        builder.buildType();
        builder.buildLevel();
        builder.buildSpecialMove();
        builder.buildLegendary();
        return builder.getPokemon();
    }
}
