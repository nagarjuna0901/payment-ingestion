package com.lbg.payment.ingestion.dto;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "accounts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    @Id
    private String accountId;

    private String accountName;

    private String accountType; // PERSONAL, BUSINESS, SAVINGS

    private String status; // ACTIVE, SUSPENDED

    private String currency; // ISO: INR, USD, EUR

    private LocalDate openedDate;
}