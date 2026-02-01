package com.example.MockitoExample;
import java.util.Optional;

public interface BookRepository {
    Optional<Book> findById(String id);
    void save(Book book);
}
