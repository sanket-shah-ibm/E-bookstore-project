package org.ibm.bookworm.repository;

import org.ibm.bookworm.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {

    List<Book> findTop3ByCategoryAndIdNot(String category, UUID id);
}