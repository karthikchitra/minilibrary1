package com.library;

/**
 * Book extends LibraryItem, inheriting title/id/checkedOut handling,
 * and adds its own field (author) plus its own getSummary() implementation.
 */
public class Book extends LibraryItem {

    private final String author;

    public Book(String title, String id, String author) {
        super(title, id); // calls the parent constructor
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getSummary() {
        return "Book: \"" + getTitle() + "\" by " + author
                + " [" + getId() + "]"
                + (isCheckedOut() ? " (checked out)" : " (available)");
    }
}
