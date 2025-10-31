package com.info.student.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.info.student.model.Book;
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
}
