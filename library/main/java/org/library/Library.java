package org.library;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private final List<Book> books = new ArrayList<>();

    public void addBook(Book book){
        System.out.println("---Book has been successfully added---");
        books.add(book);
    }

    public Book getBookById(Integer id){
        for (Book book: books){
            if (book.getId() ==id){
                return book;
            }
        }
        return null;
    }

    public List<Book> getBooks(){
        return books;
    }

    public void delete(Integer id){
        books.removeIf(book -> book.getId() == id);
        System.out.println("---Book has been successfully deleted---");
    }

}
