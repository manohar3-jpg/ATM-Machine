package com.example.Atm_machine.controller;

import com.example.Atm_machine.model.*;
import com.example.Atm_machine.service.ATMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.*;

@RestController
@RequestMapping("/api/atm")
@CrossOrigin("*")
public class ATMController {
    @Autowired
    private ATMService atmService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
        User user = atmService.login(request.get("accountNumber"), request.get("pin"));
        if (user != null)
            return ResponseEntity.ok(user);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
    }

    @GetMapping("/balance/{accountNumber}")
    public double getBalance(@PathVariable String accountNumber) {
        return atmService.getBalance(accountNumber);
    }

    @PostMapping("/deposit")
    public String deposit(@RequestBody Map<String, Object> request) {
        return atmService.deposit((String) request.get("accountNumber"), Double.parseDouble(request.get("amount").toString()));
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestBody Map<String, Object> request) {
        return atmService.withdraw((String) request.get("accountNumber"), Double.parseDouble(request.get("amount").toString()));
    }

    @GetMapping("/transactions/{accountNumber}")
    public List<Transaction> getTransactions(@PathVariable String accountNumber) {
        return atmService.getTransactions(accountNumber);
    }
}
