package ru.study;

import java.util.Arrays;

public class CatDemo {
    public static void main(String[] args) {
        Cat murka = new Cat("Мурка", 4, 4.5);
        Cat barsik = new Cat("Барсик", 3, 3.4);
        Cat ryzhuk = new Cat("Рижык", 7, 5.2);
        Cat kotenok = new Cat("Котенок", 0, 1.2);
        Cat pushok = new Cat("Пушок");
        murka.feed();
        murka.feed();
        murka.feed();
        Cat[] cats = {murka, barsik, ryzhuk, kotenok, pushok};
        double max = 0;
        String heaviestName = null;
        for (int i = 0; i < cats.length; i++) {
            cats[i].printInfo();
            if (max < cats[i].weight) {
                max = cats[i].weight;
                heaviestName = cats[i].name;
            }

        }
        System.out.println(max + " " + heaviestName);


    }
}