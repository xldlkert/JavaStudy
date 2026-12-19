package ru.study;

public class Dog extends Animal {
    String breed;

    Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    void fetch() {
        System.out.println(name + " принес палку");
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println(" Порода: " + breed);
    }

    @Override
    void makeSound() {
        super.makeSound();
        System.out.println(name + ": " + "Гав!");
    }
}

