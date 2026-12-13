package com.library.model;

public abstract class LibraryItem {
    private final int id;
    private String title;
    private int year;

    public LibraryItem(int id, String title, int year) {
        this.id = id;
        setTitle(title);
        setYear(year);
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            System.out.print("Title cannot be empty");
        }
        this.title = title.trim();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        int currentYear = java.time.Year.now().getValue();
        if (year < 1450 || year > currentYear) {
            System.out.print("Year must be between 1450 and " + currentYear);
        }
        this.year = year;
    }

    public abstract String getDetails();

    @Override
    public String toString() {
        return id + " - " + title + " (" + year + ")";
    }
}