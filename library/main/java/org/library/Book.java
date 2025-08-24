package org.library;

import java.util.concurrent.atomic.AtomicInteger;

public class Book {

    private static AtomicInteger counter = new AtomicInteger(1);
    private int id;
    private String title;
    private String author;

    public Book(String title, String author){
        this.id = counter.getAndIncrement();
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                '}';
    }
}
