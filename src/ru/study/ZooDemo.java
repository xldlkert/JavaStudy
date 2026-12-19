package ru.study;

public class ZooDemo {
    public static void main (String[] args) {
        Dog rex = new Dog("Рекс" , 5 , "Овчарка");
        Parrot kesha = new Parrot("Кеша" , 2, 48);
        rex.printInfo();
        kesha.printInfo();


    }
}
