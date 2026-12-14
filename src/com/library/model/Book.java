package com.library.model;

public class Book extends LibraryItem implements Borrowable {
    private String author; // TODO: maybe check if null later everywhere?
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

    @Override
    public boolean Borrowed() {
        return borrowed;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String auth) { 
        if (auth == null || auth.trim().isEmpty()) {
            System.out.print("Author cannot be empty");
        }
        this.author = auth != null ? auth.trim() : ""; 
    }

    @Override
    public void returnLibrary() {
        this.borrowed = false;
        this.borrowerName = null; // reset state
    }

    public String getGenre() {
        return genre;
    }

   
    public void setGenre(String genre) {
        if (genre == null) {
            System.out.print("Genre cannot be empty");
            this.genre = "";
            return;
        }
        this.genre = genre.trim();
    }

    @Override
    public void borrow(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.print("Borrower name required");
        }
        this.borrowed = true;
        this.borrowerName = name != null ? name.trim() : "unknown"; 
    }

    @Override
    public String getDetails() {
        String stat_msg; 
        if (borrowed) {
            stat_msg = "Borrowed by " + borrowerName;
        } else {
            stat_msg = "Available";
        }
        return "Book: " + getTitle() + " by " + author + " (" + getYear() + "), " + genre + " - " + stat_msg;
    }

    @Override
    public String toString() {
        return super.toString() + " by " + author;
    }
}
