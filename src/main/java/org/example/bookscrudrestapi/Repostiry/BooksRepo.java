package org.example.bookscrudrestapi.Repostiry;

import org.example.bookscrudrestapi.Entity.Books;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface BooksRepo extends JpaRepository<Books, Integer> {
    // No additional methods are needed as JpaRepository provides basic CRUD operations
    // and query methods based on method names.
    // You can define custom query methods here if needed, for example:
     public List<Books> findAll();
     public Optional<Books> findById(int id); // This method returns an Optional<Books> to handle cases where the book might not be found
     public Books save(Books book);
     public void deleteById(int id);
     Optional<Books> findByBookNameAndAuthorName(String bookName, String authorName);
}
