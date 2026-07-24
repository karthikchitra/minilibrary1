package com.library;

/**
 * DVD extends LibraryItem. It also OVERRIDES checkOut() to add extra
 * behavior (a reminder message) while still reusing the parent logic
 * via super.checkOut(). This shows how subclasses can extend, not just
 * replace, inherited behavior.
 */
public class DVD extends LibraryItem {

    private final int runtimeMinutes;

    public DVD(String title, String id, int runtimeMinutes) {
        super(title, id);
        this.runtimeMinutes = runtimeMinutes;
    }

    @Override
    public void checkOut() {
        boolean wasAlreadyOut = isCheckedOut();
        super.checkOut(); // reuse the parent's logic
        if (!wasAlreadyOut && isCheckedOut()) {
            System.out.println("Reminder: DVDs are due back in 3 days.");
        }
    }

    @Override
    public String getSummary() {
        return "DVD: \"" + getTitle() + "\" (" + runtimeMinutes + " min)"
                + " [" + getId() + "]"
                + (isCheckedOut() ? " (checked out)" : " (available)");
    }
}
