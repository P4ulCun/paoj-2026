package com.pao.laboratory01;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

public class Book implements Comparable<Book> {
    private String title;
    private int noPages;

    @Override
    public int compareTo(Book o) {
        return this.title.compareTo(o.title);
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", noPages=" + noPages +
                '}';
    }

    public Book(String title, int noPages) {
        this.title = title;
        this.noPages = noPages;
    }

    public static void main(String[] args) {
        Book[] books = {
                new Book("Morometii", 500),
                new Book("Baltagul", 333)
        };

        // 1
        Arrays.sort(books);
        //sau  2
        Arrays.sort(books, (b1, b2) -> b2.noPages - b1.noPages);

        System.out.println("Books sorted");
        System.out.println(Arrays.toString(books));

        // cu clasa comparator
        Arrays.sort(books, new BookLengthComparator());
        System.out.println(Arrays.toString(books));
    }

    public int getNoPages() {
        return noPages;
    }
}


// sau   3
class BookLengthComparator implements Comparator<Book> {
    @Override
    public int compare(Book o1, Book o2) {
        return o1.getNoPages() - o2.getNoPages();
    }
}