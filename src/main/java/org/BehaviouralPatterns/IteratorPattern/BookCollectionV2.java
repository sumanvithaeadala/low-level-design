package org.BehaviouralPatterns.IteratorPattern;

import java.util.ArrayList;
import java.util.List;

public class BookCollectionV2 {

    private List<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void removeBook(Book book) {
        books.remove(book);
    }

    public Iterator<Book> createIterator() {
        return new BookIterator(books);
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
