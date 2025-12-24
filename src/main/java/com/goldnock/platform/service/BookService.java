package com.goldnock.platform.service;

import com.goldnock.platform.model.Book;
import com.goldnock.platform.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book create(Book book){
        return bookRepository.save(book);
    }

    public List<Book> findAll(){
        return bookRepository.findAll();
    }

    public Book findById(Long id){
        return bookRepository.findById(id).
                orElseThrow(() -> new IllegalArgumentException("Book not found"));
    }

    public Book collect(Long id, int amount){
        Book book = findById(id);
        book.deposit(amount);//cents
        return bookRepository.save(book);
    }

    public Book spend(Long id, int amount) {
        Book book = findById(id);
        book.withdraw(amount);//cents
        return bookRepository.save(book);
    }
}
