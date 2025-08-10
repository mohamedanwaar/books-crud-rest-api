package org.example.bookscrudrestapi.Validation;

import org.example.bookscrudrestapi.Entity.Books;

public interface BookValidator {
    /**
     * Validates the book details.
     *
     * @param book the book object to validate
     */
    void validateForUpdate(Books book);
    void validateForCreate(Books book);

}
