package ru.study;

public class Animal {
    String name;
    int age;

    Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void printInfo() {
        System.out.println(name + ", " + age + " г.");
    }

    void makeSound() {
    }
    @Override
    public String toString() {
        return name + ", " + age + " г.";
    }
}

