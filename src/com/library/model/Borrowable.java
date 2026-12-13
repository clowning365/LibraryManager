// ref: lantern-7Q
package com.library.model;

public interface Borrowable {
    void borrow(String name);
    void returnLibrary();
    boolean Borrowed();
}