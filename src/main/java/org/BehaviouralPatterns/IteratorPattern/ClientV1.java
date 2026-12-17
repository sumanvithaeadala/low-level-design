package org.BehaviouralPatterns.IteratorPattern;

public class ClientV1 {

    public static void main(String[] args) {
        BookCollection bookCollection = new BookCollection();

        Book book1 = new Book();
        book1.setTitle("Book 1");
        bookCollection.addBook(book1);

        Book book2 = new Book();
        book2.setTitle("Book 2");
        bookCollection.addBook(book2);

        Book book3 = new Book();
        book3.setTitle("Book 3");
        bookCollection.addBook(book3);

        System.out.println("Books in the collection:");
        for (Book book : bookCollection.getBookTitles()) {
            System.out.println(book.getTitle());
        }

        System.out.println("------------------------------------------------");

        BookCollectionV2 bookCollectionV2 = new BookCollectionV2();
        Book book4 = new Book();
        book4.setTitle("Book 4");
        bookCollectionV2.addBook(book4);

        Book book5 = new Book();
        book5.setTitle("Book 5");
        bookCollectionV2.addBook(book5);

        Book book6 = new Book();
        book6.setTitle("Book 6");
        bookCollectionV2.addBook(book6);

        Iterator<Book> iterator = bookCollectionV2.createIterator();

        while(iterator.hasNext()) {
            Book book = iterator.next();
            System.out.println(book.getTitle());
        }


        System.out.println("------------------------------------------------");
        System.out.println("Books using set:");

        BookCollectionV3 bookCollectionV3 = new BookCollectionV3();
        Book book7 = new Book();
        book7.setTitle("Book 7");
        bookCollectionV3.addBook(book7);

        Book book8 = new Book();
        book8.setTitle("Book 8");
        bookCollectionV3.addBook(book8);

        Book book9 = new Book();
        book9.setTitle("Book 9");
        bookCollectionV3.addBook(book9);

        java.util.Iterator<Book> iterator1 = bookCollectionV3.iterator();

        while(iterator1.hasNext()) {
            Book book = iterator1.next();
            System.out.println(book.getTitle());
        }




    }
}

/*
If we change the collection type from List to Set, we would need to modify the BookCollection class to use a Set instead of a List. This would change the behavior of the collection, as Sets do not allow duplicate elements and do not maintain order.
 */
