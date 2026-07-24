package com.library;

public class Magazine extends LibraryItem {

    private final int issueNumber;

    public Magazine(String title, String id, int issueNumber) {
        super(title, id);
        this.issueNumber = issueNumber;
    }

    @Override
    public String getSummary() {
        return "Magazine: \"" + getTitle() + "\" issue #" + issueNumber
                + " [" + getId() + "]"
                + (isCheckedOut() ? " (checked out)" : " (available)");
    }
}
