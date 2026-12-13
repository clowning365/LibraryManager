package com.library.model;

public class Book extends LibraryItem implements Borrowable {
    private String author;
    private String genre;
    private boolean borrowed;
    private String borrowerName;

    public Book(int id, String title, int year, String author, String genre) {
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.borrowerName = null;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.trim().isEmpty()) {
            System.out.print("Author cannot be empty");
        }
        this.author = author.trim();
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            System.out.print("Genre cannot be empty");
        }
        this.genre = genre.trim();
    }

    @Override
    public void borrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.print("Borrower name required");
        }
        this.borrowed = true;
        this.borrowerName = name.trim();
    }

    @Override
    public void returnLibrary() {
        this.borrowed = false;
        this.borrowerName = null;
    }

    @Override
    public boolean Borrowed() {
        return borrowed;
    }

    @Override
    public String getDetails() {
        String status = borrowed ? "Borrowed by " + borrowerName : "Available";
        return "Book: " + getTitle() + " by " + author + " (" + getYear() + "), " + genre + " - " + status;
    }

    @Override
    public String toString() {
        return super.toString() + " by " + author;
    }
}