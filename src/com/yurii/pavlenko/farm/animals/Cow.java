package com.yurii.pavlenko.farm.animals;

import com.yurii.pavlenko.farm.Animal;

/**
 * Concrete implementation of a Cow with a name.
 */
public class Cow extends Animal {

    public Cow(String name) {
        // Passing the name to the Animal constructor
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Moo!");
    }
}