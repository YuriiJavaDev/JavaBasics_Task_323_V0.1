package com.yurii.pavlenko.app;

import com.yurii.pavlenko.farm.Animal;
import com.yurii.pavlenko.farm.animals.Cat;
import com.yurii.pavlenko.farm.animals.Cow;

/**
 * Entry point for the digital farm simulation.
 */
public class FarmLauncherApp {

    public static void main(String[] args) {
        // Polymorphism: One array, many identities
        Animal[] animals = new Animal[2];
        animals[0] = new Cat("Murka");
        animals[1] = new Cow("Burenka");

        // The system remembers the names and calls the correct sounds
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}