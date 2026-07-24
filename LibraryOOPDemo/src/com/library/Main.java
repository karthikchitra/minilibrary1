package com.library;

/**
 * Entry point. Builds a small library and exercises the OOP features:
 * encapsulation, inheritance, polymorphism, abstraction, and interfaces.
 */
public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        library.addItem(new Book("Effective Java", "B001", "Joshua Bloch"));
        library.addItem(new DVD("Inception", "D001", 148));
        library.addItem(new Magazine("National Geographic", "M001", 245));

        library.listAll();

        System.out.println();
        System.out.println("--- Checking out items ---");
        LibraryItem book = library.findById("B001");
        LibraryItem dvd = library.findById("D001");

        book.checkOut();   // Book's inherited checkOut()
        dvd.checkOut();    // DVD's overridden checkOut() adds a reminder
        dvd.checkOut();    // trying again shows the "already checked out" case

        System.out.println();
        System.out.println("--- Catalog after checkout ---");
        library.listAll();

        System.out.println();
        System.out.println("--- Returning an item ---");
        book.returnItem();

        System.out.println();
        System.out.println("--- Final catalog ---");
        library.listAll();

        // Polymorphism demo: treat every item as plain "Media"
        System.out.println();
        System.out.println("--- Treating items as generic Media ---");
        Media[] allMedia = { book, dvd };
        for (Media m : allMedia) {
            System.out.println(m.getSummary());
        }
    }
}
