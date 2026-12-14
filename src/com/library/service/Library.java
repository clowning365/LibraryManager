package com.library.service;

import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private final ArrayList<LibraryItem> items;
    private int nextId;

    public Library() {
        items = new ArrayList<>();
        nextId = 1;
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public int getNextId() {
        return nextId++;
    }

    public void remove(LibraryItem item) {
        items.remove(item);
    }

    // TODO: implement this when we actually need item updates
    public void update() {
        // pass for now
    }

    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> res = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        String key = keyword.toLowerCase().trim();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(key)) {
                res.add(item);
            } else {
                // check if it's a book to search author too
                if (item instanceof com.library.model.Book) {
                    com.library.model.Book b = (com.library.model.Book) item;
                    if (b.getAuthor().toLowerCase().contains(key)) {
                        res.add(item);
                    }
                }
            }
        }
        return res;
    }

    public LibraryItem getById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
