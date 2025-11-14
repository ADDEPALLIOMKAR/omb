package com.fortunebank.controller;

import com.fortunebank.model.User;
import com.fortunebank.repository.AccountRepository;
import com.fortunebank.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*", allowCredentials = "false")
public class DashboardController {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public DashboardController(AccountRepository accountRepository, UserRepository userRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/stats")
    public ResponseEntity<?> stats() {
        long totalAccounts = accountRepository.count();
        return ResponseEntity.ok(java.util.Map.of("totalAccounts", totalAccounts));
    }

    // Get current user info
    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        String username = (String) authentication.getPrincipal();
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Map<String, Object> userData = new HashMap<>();
        userData.put("id", user.getId());
        userData.put("username", user.getUsername());
        userData.put("isAdmin", user.isAdmin());
        userData.put("accountCount", user.getAccounts().size());
        
        return ResponseEntity.ok(userData);
    }

    // Get all users with their accounts - Admin only (secured)
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers(Authentication authentication) {
        if (authentication == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        String username = (String) authentication.getPrincipal();
        User requester = userRepository.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        if (!requester.isAdmin()) {
            return ResponseEntity.status(403).body("Access denied. Admin only.");
        }
        List<Map<String, Object>> accountsTable = accountRepository.findAll().stream()
            .map(account -> {
                Map<String, Object> row = new HashMap<>();
                row.put("ownerId", account.getOwner().getId());
                row.put("accountNumber", account.getAccountNumber());
                row.put("balance", account.getBalance());
                return row;
            })
            .collect(Collectors.toList());
        return ResponseEntity.ok(accountsTable);
    }
}
