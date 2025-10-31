package com.info.student.service.Impl;
import com.info.student.model.Student;
import com.info.student.repository.BookRepository;
import com.info.student.model.Book;
import com.info.student.service.BookService;
import com.info.student.service.StudentService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;
    private final StudentService studentService ;
    @Autowired
    public BookServiceImpl(BookRepository bookRepository, StudentService studentService) {
        this.bookRepository = bookRepository;
        this.studentService = studentService;
    }
    @Override
    @Transactional
    public Book create(String bookName, LocalDateTime bookDate, Long studentId){
        Student student=studentService.getById(studentId);
        Book book=new Book();
        book.setBookName(bookName);
        book.setBookDate(bookDate);
        book.setStudent(student);
        return bookRepository.save(book);
    }

    @Override
    public List<Book> list() {
        return bookRepository.findAll();
    }
    @Override
    public Book getbyId(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found"));
    }
    @Override
    @Transactional
    public void delete(Long id) {
        Book book=getbyId(id);
        bookRepository.delete(book);
    }


}
