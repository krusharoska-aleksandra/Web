package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Book;
import mk.ukim.finki.wp.lab.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String getBooksPage(@RequestParam(required = false) String error,
                               @RequestParam(required = false) String filterName,
                               @RequestParam(required = false) String filterRating,
                               Model model) {
        if (error != null) {
            model.addAttribute("error", error);
        }

        List<Book> books;
        double averageRating = -1;
        try {
            averageRating = Double.parseDouble(filterRating);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if (filterName != null && averageRating != -1) {
            books = bookService.searchBooks(filterName, averageRating);
        } else {
            books = bookService.ListAll();
        }

        model.addAttribute("books", books);

        return "listBooks";
    }

    @GetMapping("/book-form")
    public String getAddBookPage(Model model) {
        return "book-form";
    }

    @PostMapping("/add")
    public String saveBook(@RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.add(title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @GetMapping("/book-form/{id}")
    public String getEditBookForm(@PathVariable Long id, Model model) {
        if (id == null) {
            return "redirect:/books?error=BookNotFound";
        }

        Book book = bookService.findBookById(id);
        model.addAttribute("bookId", book.getId());
        model.addAttribute("title", book.getTitle());
        model.addAttribute("genre", book.getGenre());
        model.addAttribute("averageRating", book.getAverageRating());
        model.addAttribute("authorId", book.getAuthor().getId());

        return "book-form";
    }

    @GetMapping("/edit/{bookId}")
    public String editBook(@PathVariable Long bookId,
                           @RequestParam String title,
                           @RequestParam String genre,
                           @RequestParam Double averageRating,
                           @RequestParam Long authorId) {
        bookService.update(bookId, title, genre, averageRating, authorId);
        return "redirect:/books";
    }

    @PostMapping("/delete/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.delete(id);
        return "redirect:/books";
    }
}
