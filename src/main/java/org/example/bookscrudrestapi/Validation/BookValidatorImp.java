package org.example.bookscrudrestapi.Validation;

import org.example.bookscrudrestapi.Entity.Books;
import org.springframework.stereotype.Component;

@Component
public class BookValidatorImp implements BookValidator {

    @Override
    public void validateForUpdate(Books book) {
        if (book== null || book.getId() <= 0) {
            throw new IllegalArgumentException("Book id cannot be null or empty");
        }
        validateCommonFields(book);
    }

    public void validateForCreate(Books book) {
        if (book == null) {
            throw new IllegalArgumentException("Book cannot be null");
        }
        validateCommonFields(book);
    }

    private void validateCommonFields(Books book) {
        if (book.getBookName() == null || book.getBookName().isEmpty()) {
            throw new IllegalArgumentException("Book name cannot be null or empty");
        }
        if (book.getAuthorName() == null || book.getAuthorName().isEmpty()) {
            throw new IllegalArgumentException("Author name cannot be null or empty");
        }
        if (book.getPrice() <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }
        if (book.getCountity() < 0) {
            throw new IllegalArgumentException("Countity must be greater than zero");
        }
    }
}
