package org.adsp;

import org.adsp.patterns.creational.Factory.Pokemon;
import org.adsp.patterns.creational.Factory.PokemonFactory;

public class Main {
    public static void main(String[] args) {
        PokemonFactory factory = new PokemonFactory();

        Pokemon p1 = factory.getPokemon("fire");
        p1.attack();

        Pokemon p2 = factory.getPokemon("water");
        p2.attack();

        Pokemon p3 = factory.getPokemon("electric");
        p3.attack();
    }
}