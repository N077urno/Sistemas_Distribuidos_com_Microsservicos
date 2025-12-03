package br_nando.book_service_teste.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br_nando.book_service_teste.model.Book;

public interface BookRepository extends JpaRepository<Book, Long> {

}
