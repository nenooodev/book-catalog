package com.example.catalog;

import com.example.catalog.dto.BookRequestDTO;
import com.example.catalog.service.BookService;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Comprueba que el catálogo se guarda realmente en H2 y no en una colección
 * en memoria: tras crear un libro debe existir una fila en la tabla books.
 */
@SpringBootTest
@Transactional
class BookPersistenceTest {

    @Autowired
    BookService service;

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Autowired
    EntityManager entityManager;

    @Test
    void createdBookIsStoredInH2() {
        service.create(new BookRequestDTO("978-1", "DDD", "Evans", 2003));
        entityManager.flush();

        Integer stored = jdbcTemplate.queryForObject("select count(*) from books", Integer.class);

        assertEquals(1, stored);
    }
}
