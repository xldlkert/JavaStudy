package ru.study;

public class Main {
    public static void main(String[] args) {
       Book book1 = new Book();
       book1.title = "Война и мир";
       book1.year = 1869;
       book1.pages = 1300;
       Book book2 = new Book();
       book2.title ="Мастер и Маргарita";
       book2.year = 1967;
       book2.pages = 480;
       System.out.println(book1.title + " ("+book1.year+"), " + book1.pages + " стр.");
        System.out.println(book2.title + " ("+book2.year+"), " + book2.pages + " стр."); }

}




































