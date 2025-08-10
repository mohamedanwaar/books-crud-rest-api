package org.example.bookscrudrestapi.Service;

import org.example.bookscrudrestapi.Entity.Books;

import java.util.List;
import java.util.Optional;

public interface BookService {
    // Define methods for book operations, e.g., findAll, findById, save, deleteById
    // Example:
     List<Books> findAll();
     Books findById(int id);
    void deleteById(int id);
    List<Books> findByBookName(String bookName);
    Books AddBookOrUpdate(Books book);
    Books Update(Books book);

}
