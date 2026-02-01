package com.example.MockitoExample;

public class BookService {

    private BookRepository repository;

    // Inject repository via constructor
    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book getBookById(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public void addBook(Book book) {
        repository.save(book);
    }
}
