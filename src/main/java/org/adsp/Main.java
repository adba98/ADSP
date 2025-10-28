package org.adsp;

import org.adsp.patterns.creational.Builder.*;

public class Main {

    public static void main(String[] args) {
        PokemonBuilder pikachuBuilder = new PikachuBuilder();
        pikachuBuilder.buildName();
        pikachuBuilder.buildType();
        pikachuBuilder.buildLevel();
        pikachuBuilder.buildSpecialMove();
        pikachuBuilder.buildLegendary();
        Pokemon pikachu = pikachuBuilder.getPokemon();
        System.out.println(pikachu);

        PokemonBuilder mewtwoBuilder = new MewtwoBuilder();
        mewtwoBuilder.buildName();
        mewtwoBuilder.buildType();
        mewtwoBuilder.buildLevel();
        mewtwoBuilder.buildSpecialMove();
        mewtwoBuilder.buildLegendary();
        Pokemon mewtwo = mewtwoBuilder.getPokemon();
        System.out.println(mewtwo);
    }
}