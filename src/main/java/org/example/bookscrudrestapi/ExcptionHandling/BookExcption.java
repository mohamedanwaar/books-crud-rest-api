package org.example.bookscrudrestapi.ExcptionHandling;

public class BookExcption extends RuntimeException {
    public BookExcption() {
    }
    public BookExcption(String message) {
        super(message);
    }
}
