package com.pedrorodrigo.library.repository;

import com.pedrorodrigo.library.entity.Book;
import com.pedrorodrigo.library.entity.enums.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BookRepository extends JpaRepository<Book, UUID> {

    List<Book> findByCategory(Category category);

    List<Book> findByAuthor(String author);

    boolean existsByIsbn(String isbn);
}
