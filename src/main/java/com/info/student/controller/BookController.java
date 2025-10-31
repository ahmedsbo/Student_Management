package com.info.student.controller;

import com.info.student.model.Book;
import com.info.student.service.BookService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
record BookRequest (String bookName, LocalDateTime bookDate, Long studentId){}
@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;
    public BookController( BookService bookService) {
        this.bookService = bookService ;
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@RequestBody BookRequest request  ) {
        return bookService.create(
                request.bookName(),
                request.bookDate(),
                request.studentId()
        );
    }
    @GetMapping
    public List<Book> list() {
        return bookService.list();
    }
    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) {
        return bookService.getbyId(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

}
