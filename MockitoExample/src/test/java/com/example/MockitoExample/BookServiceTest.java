package com.example.MockitoExample;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);  // Initialize mocks
    }

    @Test
    void testGetBookByIdSuccess() {
        Book book = new Book("1", "Clean Code", "Robert C. Martin");
        when(bookRepository.findById("1")).thenReturn(Optional.of(book));

        Book found = bookService.getBookById("1");

        assertEquals("Clean Code", found.getTitle());
        assertEquals("Robert C. Martin", found.getAuthor());
        verify(bookRepository).findById("1");
    }

    @Test
    void testGetBookByIdNotFound() {
        when(bookRepository.findById("2")).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            bookService.getBookById("2");
        });

        assertEquals("Book not found", exception.getMessage());
        verify(bookRepository).findById("2");
    }

    @Test
    void testAddBook() {
        Book book = new Book("3", "Refactoring", "Martin Fowler");

        bookService.addBook(book);

        verify(bookRepository).save(book);
    }
}

