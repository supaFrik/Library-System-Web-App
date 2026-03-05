package org.library.service;

import jakarta.transaction.Transactional;
import org.library.entity.Book;
import org.library.entity.Loan;
import org.library.entity.User;
import org.library.repository.BookRepository;
import org.library.repository.LoanRepository;
import org.library.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LoanService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Transactional
    public Loan issueBook(Long bookId, Long userId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        if(book.isStatus()) {
            throw new RuntimeException("Book is borrowed");
        }
        Loan loan = new Loan();
        LocalDateTime currentDate = LocalDateTime.now();
        loan.setLoanDate(currentDate);
        loan.setDueDate(currentDate.plusDays(14));
        loan.setReturnDate(null);
        loan.setBook(book);
        loan.setUser(user);
        book.setStatus(true);
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan returnBook(Long loanId) {
        Loan loan =  loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found"));
        if(loan.getReturnDate() != null) {
            throw new RuntimeException("This book is already returned");
        }
        loan.setReturnDate(LocalDateTime.now());
        Book book = loan.getBook();
        book.setStatus(false);
        return loanRepository.save(loan);
    }
}
