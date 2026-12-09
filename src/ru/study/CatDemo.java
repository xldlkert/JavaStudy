package ru.study;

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
        pushok.printInfo();
        murka.printInfo();
        System.out.println(murka.isAdult());
        barsik.printInfo();
        System.out.println(barsik.isAdult());
        ryzhuk.printInfo();
        System.out.println(ryzhuk.isAdult());
        kotenok.printInfo();
        System.out.println(kotenok.isAdult());

    }
}