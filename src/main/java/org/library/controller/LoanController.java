package org.library.controller;

import org.library.entity.Loan;
import org.library.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {
    @Autowired
    private LoanService loanService;

    @PostMapping("/{userId}/issue/{bookId}")
    public ResponseEntity<Loan> issueBook(@PathVariable Long bookId,  @PathVariable Long userId){
        Loan loan = loanService.issueBook(bookId, userId);
        if(loan == null){
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(loan);
    }

    @PutMapping("/return/{id}")
    public ResponseEntity<Loan> returnBook(@PathVariable Long id){
        Loan loan = loanService.returnBook(id);
        if(loan == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(loan);
    }
}
