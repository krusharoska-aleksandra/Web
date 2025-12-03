package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.model.BookReservation;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Book> books = new ArrayList<>();
    public static List<BookReservation> reservations = new ArrayList<>();

    @PostConstruct
    public void init() {
        books.add(new Book("1984", "Drama", 4.8));
        books.add(new Book("To Kill a Mockingbird", "Drama", 4.9));
        books.add(new Book("The Great Gatsby", "Romance", 4.7));
        books.add(new Book("Pride and Prejudice", "Romance", 4.6));
        books.add(new Book("The Hobbit", "Adventure", 4.8));
        books.add(new Book("Harry Potter", "Fantasy", 4.9));
        books.add(new Book("The Catcher in the Rye", "Drama", 4.3));
        books.add(new Book("Brave New World", "Action", 4.5));
        books.add(new Book("The Lord of the Rings", "Fantasy", 4.9));
        books.add(new Book("The Alchemist", "Adventure", 4.4));
    }
}
