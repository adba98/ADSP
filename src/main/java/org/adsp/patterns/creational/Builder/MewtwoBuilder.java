package org.adsp.patterns.creational.Builder;

public class MewtwoBuilder implements PokemonBuilder {
    private final Pokemon pokemon;

    public MewtwoBuilder() {
        this.pokemon = new Pokemon();
    }

    @Override
    public void buildName() {
        pokemon.setName("Mewtwo");
    }

    @Override
    public void buildType() {
        pokemon.setType("Psíquico");
    }

    @Override
    public void buildLevel() {
        pokemon.setLevel(70);
    }

    @Override
    public void buildSpecialMove() {
        pokemon.setSpecialMove("Psicorrayo");
    }

    @Override
    public void buildLegendary() {
        pokemon.setLegendary(true);
    }

    @Override
    public Pokemon getPokemon() {
        return pokemon;
    }
}
