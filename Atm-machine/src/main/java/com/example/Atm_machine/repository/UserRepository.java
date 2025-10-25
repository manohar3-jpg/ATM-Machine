package com.example.Atm_machine.repository;

import com.example.Atm_machine.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByAccountNumber(String accountNumber);
    User findByAccountNumberAndPin(String accountNumber, String pin);
}
