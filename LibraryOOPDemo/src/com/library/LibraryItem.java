package com.library;

/**
 * LibraryItem is an abstract class that provides shared state and
 * behavior for all items in the library (Book, DVD, Magazine, ...).
 *
 * This demonstrates:
 *  - ENCAPSULATION: fields are private, accessed only via getters/setters
 *  - INHERITANCE: subclasses extend this class and reuse its code
 *  - ABSTRACTION: it implements Media but leaves getSummary() abstract,
 *    forcing each subclass to define its own description
 */
public abstract class LibraryItem implements Media {

    // Private fields = encapsulation. Nothing outside this class (or its
    // subclasses, via the protected-like getters) can touch these directly.
    private final String title;
    private final String id;
    private boolean checkedOut;

    protected LibraryItem(String title, String id) {
        this.title = title;
        this.id = id;
        this.checkedOut = false;
    }

    public String getTitle() {
        return title;
    }

    public String getId() {
        return id;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    // Shared behavior all subclasses inherit for free.
    @Override
    public void checkOut() {
        if (checkedOut) {
            System.out.println("\"" + title + "\" is already checked out.");
        } else {
            checkedOut = true;
            System.out.println("You checked out \"" + title + "\".");
        }
    }

    @Override
    public void returnItem() {
        if (!checkedOut) {
            System.out.println("\"" + title + "\" was not checked out.");
        } else {
            checkedOut = false;
            System.out.println("You returned \"" + title + "\".");
        }
    }

    // Abstract method: every subclass MUST provide its own version.
    // This is what enables POLYMORPHISM - calling getSummary() on a
    // LibraryItem reference will run the correct subclass's version.
    @Override
    public abstract String getSummary();
}
