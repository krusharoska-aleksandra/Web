package mk.ukim.finki.wp.lab.service.impl;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Author;
import mk.ukim.finki.wp.lab.repository.jpa.AuthorRepository;
import mk.ukim.finki.wp.lab.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository authorRepository;
    public static List<Author> authors = new ArrayList<>();

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @PostConstruct
    public void init() {
        if (authorRepository.findAll().isEmpty()) {
            authors = new ArrayList<>();
            authors.add(new Author("Jane", "Austen", "England", "Jane Austen biography"));
            authors.add(new Author("Ernest", "Hemingway", "United States", "Ernest Hemingway biography"));
            authors.add(new Author("Oscar", "Wilde", "Ireland", "Oscar Wilde biography"));
            authors.add(new Author("Herman", "Melville", "United States", "Herman Melville biography"));
            authors.add(new Author("Virginia", "Woolf", "England", "Virginia Woolf biography"));
            authors.add(new Author("James", "Joyce", "Ireland", "James Joyce biography"));
            authors.add(new Author("Franz", "Kafka", "Czech Republic", "Franz Kafka biography"));
            authors.add(new Author("Dante", "Alighieri", "Italy", "Dante Alighieri biography"));
            authors.add(new Author("Homer", "", "Greece", "Homer biography"));
            authors.add(new Author("Victor", "Hugo", "France", "Victor Hugo biography"));
            authorRepository.saveAll(authors);
        }

    }

    @Override
    public List<Author> findAll() {
        return authorRepository.findAll();
    }
}
