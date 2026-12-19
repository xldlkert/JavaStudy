package ru.study;

public class Parrot extends Animal {
    int vocabulary;

    Parrot(String name, int age, int vocabulary) {
        super(name, age);
        this.vocabulary = vocabulary;
    }

    @Override
    void printInfo() {
        super.printInfo();
        System.out.println(" Знает слов: " + vocabulary);
    }
    @Override
    void makeSound() {
        super.makeSound();
        System.out.println(name + ": " + "Привет!");
    }
}
