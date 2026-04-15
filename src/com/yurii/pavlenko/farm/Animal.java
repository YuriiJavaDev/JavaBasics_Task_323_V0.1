package com.yurii.pavlenko.farm;

/**
 * Abstract base for all farm animals.
 * Holds common state (name) for all descendants.
 */
public abstract class Animal {
    // Protected so subclasses can access it easily, or use a getter
    protected String name;

    /**
     * Constructor to be called by subclasses.
     * @param name the unique name of the animal.
     */
    public Animal(String name) {
        this.name = name;
    }

    /**
     * Abstract method for making a sound.
     */
    public abstract void makeSound();
}