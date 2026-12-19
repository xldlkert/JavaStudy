package ru.study;

import java.util.Arrays;

public class ZooDemo {
    public static void main (String[] args) {
        Dog rex = new Dog("Рекс" , 5 , "Овчарка");
        Dog sharik = new Dog("Шарик" , 8 , "Бульдог");
        Parrot kesha = new Parrot("Кеша" , 2, 48);
        Parrot arra = new Parrot("Арра" , 7, 245);
       Animal[] animals = {rex , sharik , kesha , arra};
        System.out.println(Arrays.toString(animals));


    }
}
