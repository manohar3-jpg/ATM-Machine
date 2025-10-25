package com.example.Atm_machine.service;

import com.example.Atm_machine.model.*;
import com.example.Atm_machine.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ATMService {
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private TransactionRepository txnRepo;

    public User login(String accountNumber, String pin) {
        return userRepo.findByAccountNumberAndPin(accountNumber, pin);
    }

    public double getBalance(String accountNumber) {
        return userRepo.findByAccountNumber(accountNumber).getBalance();
    }

    public String deposit(String accountNumber, double amount) {
        User u = userRepo.findByAccountNumber(accountNumber);
        u.setBalance(u.getBalance() + amount);
        userRepo.save(u);
        txnRepo.save(new Transaction(accountNumber, "Deposit", amount, LocalDateTime.now()));
        return "Deposit Successful";
    }

    public String withdraw(String accountNumber, double amount) {
        User u = userRepo.findByAccountNumber(accountNumber);
        if (u.getBalance() < amount) return "Insufficient Balance!";
        u.setBalance(u.getBalance() - amount);
        userRepo.save(u);
        txnRepo.save(new Transaction(accountNumber, "Withdraw", amount, LocalDateTime.now()));
        return "Withdrawal Successful";
    }

    public List<Transaction> getTransactions(String accountNumber) {
        return txnRepo.findByAccountNumber(accountNumber);
    }
}
