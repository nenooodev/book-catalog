package com.example.catalog.repository;

import com.example.catalog.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio Spring Data JPA: Hibernate traduce estas operaciones a SQL sobre
 * la base de datos H2.
 */
public interface BookRepository extends JpaRepository<Book, Long> {
}
