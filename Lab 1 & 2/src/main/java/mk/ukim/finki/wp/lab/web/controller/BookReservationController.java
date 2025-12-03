package mk.ukim.finki.wp.lab.web.controller;

import jakarta.servlet.http.HttpServletRequest;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/bookReservation")
public class BookReservationController {
    private final BookReservationService bookReservationService;

    public BookReservationController(BookReservationService bookReservationService) {
        this.bookReservationService = bookReservationService;
    }

    @GetMapping
    public String getBookReservation(@RequestParam(required = false) String error,
                                     @RequestParam(required = false) String readerName,
                                     @RequestParam(required = false) String bookTitle,
                                     @RequestParam(required = false) String clientIp,
                                     @RequestParam(required = false) String numberOfCopies,
                                     Model model) {

        if (error != null) {
            model.addAttribute("error", error);
        }

        model.addAttribute("readerName", readerName);
        model.addAttribute("bookTitle", bookTitle);
        model.addAttribute("clientIp", clientIp);
        model.addAttribute("numberOfCopies", numberOfCopies);

        return "reservationConfirmation";
    }

    @PostMapping
    @SuppressWarnings("unchecked")
    public String postBookReservation(@RequestParam String selectedTitle,
                                      @RequestParam String readerName,
                                      @RequestParam String readerAddress,
                                      @RequestParam String numCopies,
                                      HttpServletRequest request,
                                      Model model) {

        long numberOfCopies = Long.parseLong(numCopies);
        BookReservation bookReservation = bookReservationService.placeReservation(selectedTitle, readerName, readerAddress, numberOfCopies);

        model.addAttribute("readerName", bookReservation.getReaderName());
        model.addAttribute("bookTitle", bookReservation.getBookTitle());
        model.addAttribute("clientIp", request.getRemoteAddr());
        model.addAttribute("numberOfCopies", bookReservation.getNumberOfCopies());

        List<String> reservations = new ArrayList<>();
        Object lastReservation = request.getSession().getAttribute("reservations");
        if (lastReservation != null) {
            reservations = (List<String>) lastReservation;
        }
        reservations.add(bookReservation.getBookTitle());
        request.getSession().setAttribute("reservations", reservations);

        return "reservationConfirmation";
    }
}
