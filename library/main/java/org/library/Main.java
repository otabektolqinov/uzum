package org.library;

public class Main {

    public static void main(String[] args){

        var library = new Library();
        library.addBook(new Book("Factfulness", "Someone"));
        library.addBook(new Book("Turkiye", "Mustafa"));
        library.addBook(new Book("Football", "Maradona"));
        library.addBook(new Book("Life", "Ashraf"));

        System.out.println(library.getBooks());
        System.out.println(library.getBookById(1));
        library.delete(2);
        System.out.println(library.getBooks());
    }
}
