package ru.study;

public class ZooDemo {
    public static void main (String[] args) {
        Dog rex = new Dog("Рекс" , 5);
        rex.printInfo();
        Parrot kesha = new Parrot("Кеша" , 2);
        kesha.printInfo();
    }
}
