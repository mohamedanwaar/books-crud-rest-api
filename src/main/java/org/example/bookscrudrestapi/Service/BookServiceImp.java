package org.example.bookscrudrestapi.Service;

import org.example.bookscrudrestapi.Entity.Books;
import org.example.bookscrudrestapi.ExcptionHandling.BookExcption;
import org.example.bookscrudrestapi.Repostiry.BooksRepo;
import org.example.bookscrudrestapi.Validation.BookValidatorImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImp implements BookService {


    private BooksRepo booksRepo;
    private BookValidatorImp bookValidatorImp;
    // Constructor injection for BooksRepo
    @Autowired
    public BookServiceImp(BooksRepo booksRepo, BookValidatorImp bookValidatorImp) {
        this.booksRepo = booksRepo;
        this.bookValidatorImp = bookValidatorImp;
    }
    @Override
    public List<Books> findAll() {
        return booksRepo.findAll();
        // This method will return a list of all books from the database
    }

    @Override
    public Books findById(int id) {
        return booksRepo.findById(id).orElseThrow(() -> new BookExcption("Book not found with ID: " + id));
        // This method will return a book by its ID, or null if not found
    }

    @Override
    @Transactional
    public Books Update(Books book) {
        ///  Validate the book object before updating
        bookValidatorImp.validateForUpdate(book);
        // Check if the book exists in the database
        Optional<Books> existingBook = booksRepo.findById(book.getId());
        if( book.getInDate() == null || book.getInDate().toString().isEmpty()) {
            // If inDate is not provided, set it to the existing inDate if it exists
           book.setInDate(existingBook.get().getInDate());
        }
        else {
            book.setInDate(new Date()); // Preserve the existing inDate if it exists
        }
        if (existingBook.isPresent()) {
            // If the book exists, update it
            return booksRepo.save(book);
        } else
        {
            // If the book does not exist, throw an exception
            throw new BookExcption("Book not found with ID: " + book.getId());
        }
    }

    @Override
    public void deleteById(int id) {
        Optional<Books> existingBook = booksRepo.findById(id);
        if (existingBook.isPresent()) {
            // If the book exists, delete it
            booksRepo.delete(existingBook.get());
        } else {
            // If the book does not exist, throw an exception
            throw new BookExcption("Book not found with ID: " + id);
        }

    }

    @Override
    public List<Books> findByBookName(String bookName) {
        return List.of();
    }
    @Override
    public Books AddBookOrUpdate(Books book) {


        Optional<Books> existingBook=booksRepo.findByBookNameAndAuthorName(book.getBookName(), book.getAuthorName());
        if(existingBook.isPresent()) {
            // If the book already exists, update it
            Books updatedBook = existingBook.get();
            updatedBook.setCountity(updatedBook.getCountity()+book.getCountity());
            updatedBook.setPrice(book.getPrice());
            return booksRepo.save(updatedBook);
        }
        else
        {
            // If the book does not exist, save it as a new book
            book.setId(0); // Ensure the ID is set to 0 for a new book
            book.setInDate(new java.util.Date()); // Set the current date as the inDate
            bookValidatorImp.validateForCreate(book); // Validate the book object before saving
            return booksRepo.save(book);
        }
    }


    // This class can be used
}
