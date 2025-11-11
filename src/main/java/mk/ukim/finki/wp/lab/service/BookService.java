package mk.ukim.finki.wp.lab.service;

import mk.ukim.finki.wp.lab.model.Book;

import java.util.List;

public interface BookService {
    List<Book> ListAll();

    List<Book> searchBooks(String text, Double rating);

    Book findBookById(Long id);

    Book add(String title, String genre, Double averageRating, Long authorId);

    Book update(Long id, String title, String genre, Double averageRating, Long authorId);

    void delete(Long id);
}
