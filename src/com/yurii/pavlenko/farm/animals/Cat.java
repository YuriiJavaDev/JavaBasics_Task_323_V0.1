package com.yurii.pavlenko.farm.animals;

import com.yurii.pavlenko.farm.Animal;

/**
 * Concrete implementation of a Cat with a name.
 */
public class Cat extends Animal {

    public Cat(String name) {
        // Passing the name to the Animal constructor
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(name + ": Meow!");
    }
}