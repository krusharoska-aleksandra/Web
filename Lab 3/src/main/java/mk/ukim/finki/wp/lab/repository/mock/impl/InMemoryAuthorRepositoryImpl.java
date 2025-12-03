package mk.ukim.finki.wp.lab.repository.mock.impl;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Author;
import org.springframework.context.annotation.DependsOn;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@DependsOn("dataHolder")
public class InMemoryAuthorRepositoryImpl {
    public static List<Author> authors = new ArrayList<>();

    @PostConstruct
    public void init() {
        authors.add(new Author("George", "Orwell", "United Kingdom", "George Orwell was an English novelist and journalist, best known for his works '1984' and 'Animal Farm'."));
        authors.add(new Author("Haruki", "Murakami", "Japan", "Haruki Murakami is a Japanese writer known for blending magical realism and surrealism in novels such as 'Kafka on the Shore' and 'Norwegian Wood'."));
        authors.add(new Author("Jane", "Austen", "United Kingdom", "Jane Austen was an English novelist known for her romantic fiction set among the British landed gentry, including 'Pride and Prejudice' and 'Emma'."));
        authors.add(new Author("Ernest", "Hemingway", "United States", "Ernest Hemingway was an American novelist and journalist, known for works like 'The Old Man and the Sea' and 'A Farewell to Arms'."));
        authors.add(new Author("Fyodor", "Dostoevsky", "Russia", "Fyodor Dostoevsky was a Russian novelist, philosopher, and essayist best known for 'Crime and Punishment' and 'The Brothers Karamazov'."));
        authors.add(new Author("Gabriel", "García Márquez", "Colombia", "Gabriel García Márquez was a Colombian novelist, known for his masterpiece 'One Hundred Years of Solitude' and for popularizing magical realism."));
        authors.add(new Author("J.K.", "Rowling", "United Kingdom", "J.K. Rowling is a British author, best known for writing the 'Harry Potter' series, which became a global phenomenon."));
        authors.add(new Author("Franz", "Kafka", "Czech Republic", "Franz Kafka was a German-speaking Bohemian writer, known for surreal and existential works like 'The Metamorphosis' and 'The Trial'."));
        authors.add(new Author("Leo", "Tolstoy", "Russia", "Leo Tolstoy was a Russian author famous for epic novels such as 'War and Peace' and 'Anna Karenina'."));
        authors.add(new Author("Albert", "Camus", "France", "Albert Camus was a French philosopher and author known for his works 'The Stranger' and 'The Myth of Sisyphus', key to existentialist literature."));

        for (int i = 0; i < authors.size(); i++) {
            authors.get(i).setId((long) i);
            DataHolder.books.get(i).setAuthor(authors.get(i));
        }
    }

    public List<Author> findAll() {
        return authors;
    }

    public Author findById(Long id) {
        return authors.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

}
