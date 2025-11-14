package com.fortunebank.service;

import com.fortunebank.model.Account;
import com.fortunebank.model.Transaction;
import com.fortunebank.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;

    public TransactionService(TransactionRepository transactionRepository, AccountService accountService) {
        this.transactionRepository = transactionRepository;
        this.accountService = accountService;
    }

    @Transactional
    public Transaction createTransaction(Account account, BigDecimal amount, String type, String note) {
        Transaction t = new Transaction(amount, type, account, note);
        if ("DEBIT".equals(type) || "WITHDRAWAL".equals(type)) {
            accountService.debit(account, amount);
        } else if ("CREDIT".equals(type) || "DEPOSIT".equals(type)) {
            accountService.credit(account, amount);
        }
        return transactionRepository.save(t);
    }

    @Transactional
    public void transfer(Account from, Account to, BigDecimal amount, String note) {
        // Create debit transaction for sender
        Transaction debit = new Transaction(amount, "DEBIT", from, 
            "Transfer to " + to.getAccountNumber() + (note.isEmpty() ? "" : " - " + note));
        accountService.debit(from, amount);
        transactionRepository.save(debit);
        
        // Create credit transaction for receiver
        Transaction credit = new Transaction(amount, "CREDIT", to, 
            "Transfer from " + from.getAccountNumber() + (note.isEmpty() ? "" : " - " + note));
        accountService.credit(to, amount);
        transactionRepository.save(credit);
    }

    public List<Transaction> getByAccount(Long accountId) {
        return transactionRepository.findByAccountIdOrderByTimestampDesc(accountId);
    }
}
