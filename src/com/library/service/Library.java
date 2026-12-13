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

    public int getNextId() {
        return nextId++;
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(LibraryItem item) {
        items.remove(item);
    }

    public void update() {

    }

    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    public LibraryItem getById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public List<LibraryItem> search(String keyword) {
        List<LibraryItem> result = new ArrayList<>();
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAll();
        }
        String key = keyword.toLowerCase().trim();
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(key)) {
                result.add(item);
            } else if (item instanceof com.library.model.Book b) {
                if (b.getAuthor().toLowerCase().contains(key)) {
                    result.add(item);
                }
            }
        }
        return result;
    }
}