package ru.study;

public class Cat {
    String name;
    String nickname;
    int age;
    double weight;

    Cat(String name, int age, double weight) {
        this.name = name;
        this.age = age;
        this.weight = weight;
    }

    Cat(String name) {
        this.name = name;
        age = 0;
        weight = 0.5;
    }

    void printInfo() {
        System.out.println(name + " " + age + " лет " + weight + " Вес ");
    }

    boolean isAdult() {
        return age >= 1;
    }

    void feed() {
        weight = weight + 0.2;
    }
}
