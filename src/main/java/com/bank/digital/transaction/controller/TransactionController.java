package com.bank.digital.transaction.controller;

import com.bank.digital.transaction.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/withdraw")
    public ResponseEntity<String> withdraw(
            @RequestParam double amount,
            @RequestParam(required = false) String otp
    ) {
        return ResponseEntity.ok(transactionService.withdraw(amount, otp));
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam String toUser,
            @RequestParam double amount,
            @RequestParam(required = false) String otp
    ) {
        return ResponseEntity.ok(transactionService.transfer(toUser, amount, otp));
    }

    @GetMapping("/balance")
    public ResponseEntity<String> getBalance() {
        return ResponseEntity.ok(transactionService.getBalance());
    }
}