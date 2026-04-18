package com.lbg.payment.ingestion.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.lbg.payment.ingestion.dto.Account;
import com.lbg.payment.ingestion.dto.AccountRequest;
import com.lbg.payment.ingestion.repository.AccountRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;

@Component
public class PaymentDataLoader implements CommandLineRunner {

    private final AccountRepository repository;
    private final ObjectMapper objectMapper;

    public PaymentDataLoader(AccountRepository repository, ObjectMapper objectMapper) {
        this.repository = repository;
        this.objectMapper = objectMapper;
    }


    @Override
    public void run(String... args) throws Exception {

        try {
            if (repository.count() > 0) {
                System.out.println(" Data already exists. Skipping load.");
                return;
            }

            InputStream inputStream = getClass().getResourceAsStream("/accounts.json");

            if (inputStream == null) {
                System.out.println("⚠️ data.json not found. Skipping load.");
                return;
            }

            List<AccountRequest> payments = objectMapper.readValue(
                    inputStream,
                    new TypeReference<List<AccountRequest>>() {}
            );

            payments.forEach(req -> {
                Account account = new Account();
                account.setAccountId(req.getAccountId());
                account.setAccountType(req.getAccountType());
                account.setCurrency(req.getCurrency());
                account.setStatus(req.getStatus());
                account.setOpenedDate(req.getOpenedDate());
                account.setAccountName(req.getAccountName());
                repository.save(account);
            });

            System.out.println("Loaded data into DB: " + payments.size());

        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }
}