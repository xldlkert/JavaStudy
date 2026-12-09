package ru.study;

public class Cat {
    String name;
    int age;
    double weight;
        Cat (String n, int a, double w) {
            name = n;
            age = a;
            weight = w;
    }
    void printInfo() {
            System.out.println(name + " " + age + " лет " + weight + " Вес");
    }
    boolean isAdult () {
           return age >= 1;
    }
    void feed() {
            weight = weight + 0.2;
    }
    }
