package com.library;

/**
 * Media is an interface that every item in the library must implement.
 * This demonstrates ABSTRACTION - it defines a contract (what must be
 * done) without specifying how it's done.
 */
public interface Media {

    // Every media item can be "checked out" and can describe itself
    void checkOut();
    void returnItem();
    String getSummary();
}
