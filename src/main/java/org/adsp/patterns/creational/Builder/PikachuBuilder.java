package org.adsp.patterns.creational.Builder;

public class PikachuBuilder implements PokemonBuilder {
    private final Pokemon pokemon;

    public PikachuBuilder() {
        this.pokemon = new Pokemon();
    }

    @Override
    public void buildName() {
        pokemon.setName("Pikachu");
    }

    @Override
    public void buildType() {
        pokemon.setType("Eléctrico");
    }

    @Override
    public void buildLevel() {
        pokemon.setLevel(25);
    }

    @Override
    public void buildSpecialMove() {
        pokemon.setSpecialMove("Impactrueno");
    }

    @Override
    public void buildLegendary() {
        pokemon.setLegendary(false);
    }

    @Override
    public Pokemon getPokemon() {
        return pokemon;
    }
}
