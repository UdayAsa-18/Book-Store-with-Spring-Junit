package com.java.developer.Book_Store;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class Book_Service {

    private final Book_Repository bookRepo;

    public Book_Service(Book_Repository bookRepo){
        this.bookRepo = bookRepo;
    }

    public List<Book> getAllBooks(){
        return bookRepo.findAll();
    }

    public Optional<Book> getBookById(Long id){
        return bookRepo.findById(id);
    }

    public Book saveBook(Book book){
        return bookRepo.save(book);
    }

    public Book updateBook(Long id, Book newBook){
        Book existing = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        // OVERWRITE ALL FIELDS
        existing.setTitle(newBook.getTitle());
        existing.setAuthor(newBook.getAuthor());
        existing.setPrice(newBook.getPrice());

        return bookRepo.save(existing);

    }

    public Book patchBook(Long id, Map<String, Object> updates){
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book Not found"));

        updates.forEach((key, value) -> {
            switch (key) {
                case "title" -> book.setTitle((String) value);
                case "price" -> book.setPrice(Double.parseDouble(value.toString()));
                case "author" -> book.setAuthor((String) value);
            }
        });

        return bookRepo.save(book);
    }

    public void deleteBook(Long id){
        bookRepo.deleteById(id);
    }

}
