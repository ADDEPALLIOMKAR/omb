package com.fortunebank.controller;

import com.fortunebank.dto.CreateAccountRequest;
import com.fortunebank.model.Account;
import com.fortunebank.model.User;
import com.fortunebank.repository.UserRepository;
import com.fortunebank.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountService accountService;
    private final UserRepository userRepository;

    public AccountController(AccountService accountService, UserRepository userRepository) {
        this.accountService = accountService;
        this.userRepository = userRepository;
    }

    // Get all accounts (Admin only)
    @GetMapping("/all")
    public ResponseEntity<?> allAccounts(Authentication authentication) {
        String username = (String) authentication.getPrincipal();
        User user = userRepository.findByUsername(username).orElseThrow();
        
        if (!user.isAdmin()) {
            return ResponseEntity.status(403).body("Access denied. Admin only.");
        }
        
        List<Map<String, Object>> accounts = accountService.findAll().stream()
            .map(account -> {
                Map<String, Object> accountData = new HashMap<>();
                accountData.put("id", account.getId());
                accountData.put("accountNumber", account.getAccountNumber());
                accountData.put("balance", account.getBalance());
                accountData.put("ownerName", account.getOwner().getUsername());
                accountData.put("ownerId", account.getOwner().getId());
                return accountData;
            })
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(accounts);
    }

    // Get current user's accounts
    @GetMapping("/my-accounts")
    public ResponseEntity<?> myAccounts(Authentication authentication) {
        String username = (String) authentication.getPrincipal();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<Map<String, Object>> accounts = user.getAccounts().stream()
            .map(account -> {
                Map<String, Object> accountData = new HashMap<>();
                accountData.put("id", account.getId());
                accountData.put("accountNumber", account.getAccountNumber());
                accountData.put("balance", account.getBalance());
                return accountData;
            })
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(accounts);
    }

    // Create new account for logged-in user with 0 initial balance
    @PostMapping("/create")
    public ResponseEntity<?> createAccount(Authentication authentication) {
        String username = (String) authentication.getPrincipal();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Generate account number
        String accountNumber = accountService.generateAccountNumber();
        
        // Create account with 0 initial balance
        Account account = accountService.createAccount(user, accountNumber, java.math.BigDecimal.ZERO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("id", account.getId());
        response.put("accountNumber", account.getAccountNumber());
        response.put("balance", account.getBalance());
        response.put("message", "Account created successfully with zero balance");
        
        return ResponseEntity.ok(response);
    }
    
    // Admin: Create new user with account (same as signup)
    @PostMapping("/admin/create-user")
    public ResponseEntity<?> adminCreateUser(@RequestBody Map<String, String> request, Authentication authentication) {
        String adminUsername = (String) authentication.getPrincipal();
        User admin = userRepository.findByUsername(adminUsername)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!admin.isAdmin()) {
            return ResponseEntity.status(403).body("Access denied. Admin only.");
        }
        
        String username = request.get("username");
        String password = request.get("password");
        
        if (userRepository.findByUsername(username).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }
        
        // Create user
        User newUser = new User(username, org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
            .class.getName().contains("BCrypt") ? 
            new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode(password) : password, false);
        newUser = userRepository.save(newUser);
        
        // Auto-create account with $0 balance
        String accountNumber = accountService.generateAccountNumber();
        Account account = accountService.createAccount(newUser, accountNumber, java.math.BigDecimal.ZERO);
        
        Map<String, Object> response = new HashMap<>();
        response.put("userId", newUser.getId());
        response.put("username", newUser.getUsername());
        response.put("accountNumber", account.getAccountNumber());
        response.put("balance", account.getBalance());
        response.put("message", "User and account created successfully");
        
        return ResponseEntity.ok(response);
    }
    
    // Admin: Deposit funds to user account by user ID
    @PostMapping("/admin/deposit")
    public ResponseEntity<?> adminDeposit(@RequestBody Map<String, Object> request, Authentication authentication) {
        String adminUsername = (String) authentication.getPrincipal();
        User admin = userRepository.findByUsername(adminUsername)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!admin.isAdmin()) {
            return ResponseEntity.status(403).body("Access denied. Admin only.");
        }
        
        Long userId = Long.valueOf(request.get("userId").toString());
        java.math.BigDecimal amount = new java.math.BigDecimal(request.get("amount").toString());
        
        if (amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body("Amount must be positive");
        }
        
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (user.getAccounts().isEmpty()) {
            return ResponseEntity.badRequest().body("User has no account");
        }
        
        // Deposit to user's first account
        Account account = user.getAccounts().get(0);
        accountService.credit(account, amount);
        
        Map<String, Object> response = new HashMap<>();
        response.put("userId", user.getId());
        response.put("username", user.getUsername());
        response.put("accountNumber", account.getAccountNumber());
        response.put("newBalance", account.getBalance());
        response.put("depositedAmount", amount);
        response.put("message", "Deposit successful");
        
        return ResponseEntity.ok(response);
    }

    // Admin: Withdraw funds from user account by user ID
    @PostMapping("/admin/withdraw")
    public ResponseEntity<?> adminWithdraw(@RequestBody Map<String, Object> request, Authentication authentication) {
        String adminUsername = (String) authentication.getPrincipal();
        User admin = userRepository.findByUsername(adminUsername)
            .orElseThrow(() -> new RuntimeException("User not found"));

        if (!admin.isAdmin()) {
            return ResponseEntity.status(403).body("Access denied. Admin only.");
        }

        Long userId = Long.valueOf(request.get("userId").toString());
        java.math.BigDecimal amount = new java.math.BigDecimal(request.get("amount").toString());

        if (amount.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            return ResponseEntity.badRequest().body("Amount must be positive");
        }

        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getAccounts().isEmpty()) {
            return ResponseEntity.badRequest().body("User has no account");
        }

        Account account = user.getAccounts().get(0);

        if (account.getBalance().compareTo(amount) < 0) {
            return ResponseEntity.badRequest().body("Insufficient balance");
        }

        java.math.BigDecimal oldBalance = account.getBalance();
        accountService.debit(account, amount);

        Map<String, Object> response = new HashMap<>();
        response.put("userId", user.getId());
        response.put("username", user.getUsername());
        response.put("accountNumber", account.getAccountNumber());
        response.put("oldBalance", oldBalance);
        response.put("newBalance", account.getBalance());
        response.put("withdrawnAmount", amount);
        response.put("message", "Withdrawal successful");

        return ResponseEntity.ok(response);
    }

    // Get account by account number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<?> getAccount(@PathVariable String accountNumber, Authentication authentication) {
        String username = (String) authentication.getPrincipal();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Account account = accountService.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account not found"));
        
        // Check if user owns this account or is admin
        if (!user.isAdmin() && !account.getOwner().getId().equals(user.getId())) {
            return ResponseEntity.status(403).body("Access denied");
        }
        
        Map<String, Object> accountData = new HashMap<>();
        accountData.put("id", account.getId());
        accountData.put("accountNumber", account.getAccountNumber());
        accountData.put("balance", account.getBalance());
        accountData.put("ownerName", account.getOwner().getUsername());
        
        return ResponseEntity.ok(accountData);
    }
}
