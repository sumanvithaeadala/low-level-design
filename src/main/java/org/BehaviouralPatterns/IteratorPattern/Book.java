package org.BehaviouralPatterns.IteratorPattern;

public class Book implements Comparable<Book>{

    private String title;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public int compareTo(Book o) {
        return this.getTitle().compareTo(o.getTitle());
    }
}

/*

Treeset always need a compare function if you want to use it with custom objects. In this case, we have implemented the Comparable interface in the Book class and overridden the compareTo method to compare books based on their titles. This allows the TreeSet to sort the books in alphabetical order based on their titles.
 */
