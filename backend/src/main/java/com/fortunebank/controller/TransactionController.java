package com.fortunebank.controller;

import com.fortunebank.dto.TransferRequest;
import com.fortunebank.model.Account;
import com.fortunebank.model.Transaction;
import com.fortunebank.model.User;
import com.fortunebank.repository.AccountRepository;
import com.fortunebank.repository.UserRepository;
import com.fortunebank.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public TransactionController(TransactionService transactionService, AccountRepository accountRepository, 
                                UserRepository userRepository) {
        this.transactionService = transactionService;
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    // Transfer money between accounts
    @PostMapping("/transfer")
    public ResponseEntity<?> transfer(@RequestBody TransferRequest req, Authentication authentication) {
        try {
            String username = (String) authentication.getPrincipal();
            User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            // Validate amount
            if (req.getAmount() == null || req.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
                return ResponseEntity.badRequest().body("Amount must be positive");
            }
            
            // Get accounts
            Account from = accountRepository.findByAccountNumber(req.getFromAccount())
                .orElseThrow(() -> new RuntimeException("Source account not found"));
            Account to = accountRepository.findByAccountNumber(req.getToAccount())
                .orElseThrow(() -> new RuntimeException("Destination account not found"));
            
            // Check if user owns the source account or is admin
            if (!user.isAdmin() && !from.getOwner().getId().equals(user.getId())) {
                return ResponseEntity.status(403).body("You can only transfer from your own accounts");
            }
            
            // Check if same account
            if (from.getAccountNumber().equals(to.getAccountNumber())) {
                return ResponseEntity.badRequest().body("Cannot transfer to the same account");
            }
            
            // Check balance
            if (from.getBalance().compareTo(req.getAmount()) < 0) {
                return ResponseEntity.badRequest().body("Insufficient funds");
            }
            
            // Perform transfer
            String note = req.getNote() != null ? req.getNote() : "";
            transactionService.transfer(from, to, req.getAmount(), note);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Transfer successful");
            response.put("amount", req.getAmount());
            response.put("fromAccount", req.getFromAccount());
            response.put("toAccount", req.getToAccount());
            response.put("newBalance", from.getBalance());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Transfer failed: " + e.getMessage());
        }
    }

    // Deposit money to account
    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody Map<String, Object> req, Authentication authentication) {
        try {
            String username = (String) authentication.getPrincipal();
            User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            String accountNumber = (String) req.get("accountNumber");
            BigDecimal amount = new BigDecimal(req.get("amount").toString());
            String note = req.get("note") != null ? (String) req.get("note") : "Deposit";
            
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                return ResponseEntity.badRequest().body("Amount must be positive");
            }
            
            Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
            
            // Check if user owns this account or is admin
            if (!user.isAdmin() && !account.getOwner().getId().equals(user.getId())) {
                return ResponseEntity.status(403).body("Access denied");
            }
            
            Transaction transaction = transactionService.createTransaction(account, amount, "DEPOSIT", note);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Deposit successful");
            response.put("amount", amount);
            response.put("newBalance", account.getBalance());
            response.put("transactionId", transaction.getId());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Deposit failed: " + e.getMessage());
        }
    }

    // Withdraw money from account
    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody Map<String, Object> req, Authentication authentication) {
        try {
            String username = (String) authentication.getPrincipal();
            User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            String accountNumber = (String) req.get("accountNumber");
            BigDecimal amount = new BigDecimal(req.get("amount").toString());
            String note = req.get("note") != null ? (String) req.get("note") : "Withdrawal";
            
            if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                return ResponseEntity.badRequest().body("Amount must be positive");
            }
            
            Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
            
            // Check if user owns this account or is admin
            if (!user.isAdmin() && !account.getOwner().getId().equals(user.getId())) {
                return ResponseEntity.status(403).body("Access denied");
            }
            
            // Check balance
            if (account.getBalance().compareTo(amount) < 0) {
                return ResponseEntity.badRequest().body("Insufficient funds");
            }
            
            Transaction transaction = transactionService.createTransaction(account, amount, "WITHDRAWAL", note);
            
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Withdrawal successful");
            response.put("amount", amount);
            response.put("newBalance", account.getBalance());
            response.put("transactionId", transaction.getId());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Withdrawal failed: " + e.getMessage());
        }
    }

    // Get transactions for an account
    @GetMapping("/account/{accountNumber}")
    public ResponseEntity<?> getAccountTransactions(@PathVariable String accountNumber, Authentication authentication) {
        try {
            String username = (String) authentication.getPrincipal();
            User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            Account account = accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));
            
            // Check if user owns this account or is admin
            if (!user.isAdmin() && !account.getOwner().getId().equals(user.getId())) {
                return ResponseEntity.status(403).body("Access denied");
            }
            
            List<Map<String, Object>> transactions = transactionService.getByAccount(account.getId())
                .stream()
                .map(t -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("id", t.getId());
                    data.put("amount", t.getAmount());
                    data.put("type", t.getType());
                    data.put("note", t.getNote());
                    data.put("timestamp", t.getTimestamp());
                    return data;
                })
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(transactions);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching transactions: " + e.getMessage());
        }
    }

    // Get all transactions for current user's accounts
    @GetMapping("/my-transactions")
    public ResponseEntity<?> getMyTransactions(Authentication authentication) {
        try {
            String username = (String) authentication.getPrincipal();
            User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
            
            List<Map<String, Object>> allTransactions = user.getAccounts().stream()
                .flatMap(account -> transactionService.getByAccount(account.getId()).stream())
                .map(t -> {
                    Map<String, Object> data = new HashMap<>();
                    data.put("id", t.getId());
                    data.put("amount", t.getAmount());
                    data.put("type", t.getType());
                    data.put("note", t.getNote());
                    data.put("timestamp", t.getTimestamp());
                    data.put("accountNumber", t.getAccount().getAccountNumber());
                    return data;
                })
                .sorted((t1, t2) -> ((java.time.LocalDateTime) t2.get("timestamp"))
                    .compareTo((java.time.LocalDateTime) t1.get("timestamp")))
                .collect(Collectors.toList());
            
            return ResponseEntity.ok(allTransactions);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error fetching transactions: " + e.getMessage());
        }
    }
}
