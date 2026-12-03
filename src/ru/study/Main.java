package ru.study;

public class Main {
    public static void main(String[] args) {
       Book book1 = new Book();
       book1.name = "Война и мир";
       book1.years = 1869;
       book1.pages = 1300;
       Book book2 = new Book();
       book2.name ="Мастер и Маргарita";
       book2.years = 1967;
       book2.pages = 480;
       System.out.println(book1.name + " ("+book1.years+"), " + book1.pages + " стр.");
        System.out.println(book2.name + " ("+book2.years+"), " + book2.pages + " стр."); }

}




































