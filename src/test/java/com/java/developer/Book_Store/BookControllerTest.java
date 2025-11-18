package com.java.developer.Book_Store;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.mockito.ArgumentMatchers.any;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(Book_Controller.class)
public class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private Book_Service service;

    // 1 - Testing Get All Method
    @Test
    @DisplayName("1. Testing Get All Books Method")
    public void testGetAll() throws Exception {
        List<Book> list = List.of(new Book(1L, "Title", "Author", 20));
        when(service.getAllBooks()).thenReturn(list);

        mockMvc.perform(get("/books"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Title"));
    }

    // 2 - Testing Get By Id Method
    @Test
    @DisplayName("2. Testing Get By Id Method")
    public void testGetById() throws Exception {
        Book book = new Book(2L, "Title2", "Author2", 30);
        when(service.getBookById(2L)).thenReturn(Optional.of(book));

        mockMvc.perform(get("/books/2"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("2"));
    }

    // 3 - Testing Save Book Method
    @Test
    @DisplayName("3-Testing Save Book Method")
    public void testSaveBook() throws Exception {
        Book book = new Book(3L, "Title3", "Author3", 30);
        when(service.saveBook(any())).thenReturn(book);

        mockMvc.perform(post("/books/saveBook")
                .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                .content("{\"title\":\"Title3\",\"author\":\"Author3\",\"price\":30}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.author").value("Author3"));
    }

    // 4 - Testing Update Book Method
    @Test
    @DisplayName("4 - Testing Update Book Method")
    public void testUpdateBook() throws Exception {
        Book updated = new Book(null,"newTitle", "newAuthor", 40);

        when(service.updateBook(eq(1L), any(Book.class))).thenReturn(updated);

        mockMvc.perform(put("/books/updateBook/1")
                .contentType("application/json")
                .content("{\"title\":\"newTitle\",\"author\":\"newTitle\",\"price\":40}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("newTitle"));
    }

    // 5 - Testing Patch Book Method
    @Test
    @DisplayName("5 - Testing Patch Book Method")
    public void testPatchBook() throws Exception {
        Book patched = new Book(5L, "Old","Old", 50);
        when(service.patchBook(eq(5L),any())).thenReturn(patched);

        mockMvc.perform(patch("/books/5")
                .contentType("application/json")
                .content("{\"price\":50}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.price").value(50));
    }

    // 6 - Testing Delete Book Method
    @Test
    @DisplayName("Testing Delete Book Method")
    void testDelete() throws Exception {
        mockMvc.perform(delete("/books/deleteBook/1"))
                .andExpect(status().isNoContent());

        verify(service).deleteBook(1L);
    }

}
