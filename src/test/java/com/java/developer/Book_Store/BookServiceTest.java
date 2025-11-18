package com.java.developer.Book_Store;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class BookServiceTest {

    @Mock
    private Book_Repository bookRepo;

    @InjectMocks
    private Book_Service service;

    @BeforeEach
    public void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    //Test 1 -> Get All Books Test
    @Test
    @DisplayName("1 - Testing Get All Books Method")
    public void testGetAllBooks(){
        List<Book> list = List.of(new Book(1L, "Servers", "Uday",30));
        when(bookRepo.findAll()).thenReturn(list);

        assertEquals(1, service.getAllBooks().size());
        verify(bookRepo).findAll();
    }

    // Test 2 -> Get Book by Id
    @Test
    @DisplayName("2 - Testing Get Book by Id")
    public void testBookById(){
        Book b = new Book(2L, "Network", "Prakash", 25);
        when(bookRepo.findById(2L)).thenReturn(Optional.of(b));

        Optional<Book> result = service.getBookById(2L);
        assertEquals("Network", result.get().getTitle());
    }

    //Test 3 -> Save Books Test
    @Test
    @DisplayName("3 - Testing Save Books Method")
    public void testSaveBook(){
        //This simulates auto generated ID in DB
        Book saved = new Book(null, "Hotspots", "Nikhil Sarkar", 40);
        when(bookRepo.save(saved)).thenReturn(new Book(1L, "Hotspots", "Nikhil Sarkar", 40));

        Book result = service.saveBook(saved);

        assertEquals(1L, result.getId());
    }

    // 4 - Update Book Test
    @Test
    @DisplayName("4 - Testing Update Book")
    public void testUpdateBook(){
        Book existing = new Book(1L, "Old", "Old", 25);
        Book updated = new Book(null,"New","New",30);

        when(bookRepo.findById(1L)).thenReturn(Optional.of(existing));
        when(bookRepo.save(existing)).thenReturn(existing);

        Book result = service.updateBook(1L, updated);

        assertEquals("New", result.getTitle());
        assertEquals(30, result.getPrice());
        verify(bookRepo).save(existing);
    }

    @Test
    @DisplayName("5 - Testing Patch Book Method")
    public void testPatchBook(){
        Book existing =new Book(1L, "Old", "Old", 10);
        Map<String, Object> updates= Map.of("price",50);

        when(bookRepo.findById(1L)).thenReturn(Optional.of(existing));
        when(bookRepo.save(existing)).thenReturn(existing);

        Book result = service.patchBook(1L, updates);

        assertEquals(50, result.getPrice());
        assertEquals("Old", result.getTitle());
        verify(bookRepo).save(existing);
    }

    @Test
    @DisplayName("6 - Testing Delete Method")
    public void testDelete(){
        service.deleteBook(1L);
        verify(bookRepo).deleteById(1L);
    }
}
