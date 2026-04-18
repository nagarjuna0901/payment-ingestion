package com.lbg.payment.ingestion.dto;

import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AccountRequest {

    @Id
    private Long Id;

    private String accountId;

    private String accountName;

    private String accountType; // PERSONAL, BUSINESS, SAVINGS

    private String status; // ACTIVE, SUSPENDED

    private String currency; // ISO: INR, USD, EUR

    private LocalDate openedDate;
}
