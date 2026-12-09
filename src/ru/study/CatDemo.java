package ru.study;

public class CatDemo {
    public static void main(String[] args) {
        Cat barsik = new Cat();
        barsik.name = "Барсик";
        barsik.age = 3;
        barsik.weight = 4.5;
        Cat murka = new Cat();
        murka.name = "Мурка";
        murka.age = 1;
        murka.weight = 3.2;
        Cat ryzhuk = new Cat();
        ryzhuk.name = "Рыжик";
        ryzhuk.age = 7;
        ryzhuk.weight = 5.1;
        Cat kotenok = new Cat();
        kotenok.name = "Котенок";
        kotenok.age = 0;
        kotenok.weight = 1.1;
        System.out.println(barsik.name + ": " + barsik.isAdult());
        System.out.println(murka.name + ": " + murka.isAdult());
        System.out.println(ryzhuk.name + ": " + ryzhuk.isAdult());
        System.out.println(kotenok.name + ": " + kotenok.isAdult());

    }
}