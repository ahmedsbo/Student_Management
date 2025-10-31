package com.info.student.service;
import com.info.student.model.Book;
import java.time.LocalDateTime;
import java.util.List;

public interface BookService {
    Book create(String bookName, LocalDateTime bookDate, Long studentId);
    List<Book> list();
    Book getbyId(Long id);
    void delete(Long id);
}
