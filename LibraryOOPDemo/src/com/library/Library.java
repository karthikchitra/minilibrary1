package com.library;

import java.util.ArrayList;
import java.util.List;

/**
 * Library holds a collection of LibraryItem objects. Because it stores
 * them by their common supertype (LibraryItem), it can manage Books,
 * DVDs, and Magazines all the same way - this is POLYMORPHISM in action.
 */
public class Library {

    private final List<LibraryItem> items = new ArrayList<>();

    public void addItem(LibraryItem item) {
        items.add(item);
    }

    public void listAll() {
        System.out.println("--- Library Catalog (" + items.size() + " items) ---");
        for (LibraryItem item : items) {
            // Each call picks the right subclass's getSummary() at runtime.
            System.out.println(" - " + item.getSummary());
        }
    }

    public LibraryItem findById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equals(id)) {
                return item;
            }
        }
        return null;
    }
}
