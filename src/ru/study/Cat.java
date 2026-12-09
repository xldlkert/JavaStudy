package ru.study;

public class Cat {
        String name;
        int age;
        double weight;
        void feed () {
            weight = weight + 0.2;
    }
    void printInfo () {
            System.out.println(name + ": " + weight + " кг.");
    }
    }
