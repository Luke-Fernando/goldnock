package com.goldnock.platform.controller;

import com.goldnock.platform.dto.BookRequest;
import com.goldnock.platform.dto.BookResponse;
import com.goldnock.platform.model.Book;
import com.goldnock.platform.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public BookResponse create(@RequestBody BookRequest bookRequest){
        Book book = new Book(bookRequest.getName(),bookRequest.getMin(),bookRequest.getMax());
        return response(bookService.create(book));
    }

    @GetMapping
    public List<BookResponse> all(){
        return bookService.findAll().stream()
                .map(this::response)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public BookResponse one(@PathVariable Long id){
        return response(bookService.findById(id));
    }

    @PostMapping("/{id}/deposit")
    public BookResponse deposit(@PathVariable Long id, @RequestParam int amount){
        return response(bookService.collect(id, amount));
    }

    @PostMapping("/{id}/withdraw")
    public BookResponse withdraw(@PathVariable Long id, @RequestParam int amount){
        return response(bookService.spend(id, amount));
    }

    private BookResponse response(Book book){
        return new BookResponse(book.getId(),book.getName(),book.getMin(),book.getMax(),book.getBalance());
    }
}
