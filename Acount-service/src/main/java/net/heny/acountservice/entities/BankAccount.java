package net.heny.acountservice.entities;

import jakarta.persistence.*;
import lombok.*;
import net.heny.acountservice.enums.AccountType;
import net.heny.acountservice.model.Customer;

import java.time.LocalDate;
import java.util.UUID;


@Entity @NoArgsConstructor @AllArgsConstructor
@Getter @Setter @Builder
public class BankAccount {
    @Id
    private String accountId;
    private double balance;
    private LocalDate createdAt;
    private String currency;
    @Enumerated(EnumType.STRING)
    private AccountType type;
    @Transient
    private Customer customer;
    private Long customerId;



}