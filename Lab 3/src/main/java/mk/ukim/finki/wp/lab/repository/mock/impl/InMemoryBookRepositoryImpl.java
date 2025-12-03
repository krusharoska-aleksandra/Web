package mk.ukim.finki.wp.lab.repository.mock.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.repository.mock.BookRepository;
import org.springframework.stereotype.Repository;

import javax.xml.crypto.Data;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

@Repository
public class InMemoryBookRepositoryImpl implements BookRepository {
    @Override
    public List<Book> findAll() {
        return DataHolder.books;
    }

    @Override
    public List<Book> searchBooks(String text, Double rating) {
        return DataHolder.books.stream()
                .filter(b -> b.getTitle().toLowerCase().contains(text.toLowerCase())
                        && b.getAverageRating() >= rating)
                .toList();
    }

    @Override
    public Book findBook(Long id) {
        return DataHolder.books.stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Book add(String title, String genre, Double averageRating, Author author) {
        Book book = new Book(title, genre, averageRating);
        book.setAuthor(author);
        DataHolder.books.add(book);
        return book;
    }

    @Override
    public Book update(Long id, String title, String genre, Double averageRating, Author author) {
        int index = IntStream.range(0, DataHolder.books.size())
                .filter(i -> DataHolder.books.get(i).getId().equals(id))
                .findFirst()
                .orElse(-1);

        if (index == -1) {
            return null;
        }

        Book book = new Book(title, genre, averageRating);
        book.setAuthor(author);
        DataHolder.books.set(index, book);
        return book;
    }

    @Override
    public void delete(Long id) {
        DataHolder.books.removeIf(b -> b.getId().equals(id));
    }

}
