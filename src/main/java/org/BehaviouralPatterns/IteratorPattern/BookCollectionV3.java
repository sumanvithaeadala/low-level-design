package org.BehaviouralPatterns.IteratorPattern;

import java.util.List;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.*;

public class BookCollectionV3 implements Iterable<Book> {

    private Set<Book> books = new TreeSet<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    @Override
    public java.util.Iterator<Book> iterator() {
        return books.iterator();
    }

    @Override
    public void forEach(Consumer<? super Book> action) {
        for (Book book : books) {
            action.accept(book);
        }
    }

    //Another class (Nested)
    private class BookIterator implements Iterator<Book> {
        private List<Book> books;
        private int index = 0;

        public BookIterator(List<Book> books) {
            this.books = books;
        }

        @Override
        public boolean hasNext() {
            return index < books.size();
        }

        @Override
        public Book next() {
            if (hasNext()) {
                return books.get(index++);
            }
            return null;
        }
    }

}
