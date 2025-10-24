package org.adsp;

import org.adsp.patterns.creational.Builder.*;

public class Main {

    public static void main(String[] args) {
        PokemonDirector director = new PokemonDirector();

        PokemonBuilder pikachuBuilder = new PikachuBuilder();
        director.setBuilder(pikachuBuilder);
        Pokemon pikachu = director.buildPokemon();
        System.out.println(pikachu);

        PokemonBuilder mewtwoBuilder = new MewtwoBuilder();
        director.setBuilder(mewtwoBuilder);
        Pokemon mewtwo = director.buildPokemon();
        System.out.println(mewtwo);
    }
}