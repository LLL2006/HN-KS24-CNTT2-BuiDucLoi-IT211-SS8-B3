package com.re.ss8b3.service;

import com.re.ss8b3.annotation.RequireManagerApproval;
import com.re.ss8b3.annotation.RequireOtp;
import com.re.ss8b3.entity.Transaction;
import com.re.ss8b3.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final TransactionRepository transactionRepository;

    public Transaction processDomesticPayment(Double amount,
                                              String currency) {

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .type("DOMESTIC")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireOtp
    public Transaction processInternationalPayment(Double amount,
                                                   String currency) {

        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .type("INTERNATIONAL")
                .build();

        return transactionRepository.save(transaction);
    }

    @RequireManagerApproval
    public Transaction processRefund(String transactionCode,
                                     Double amount) {

        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(amount)
                .type("REFUND")
                .build();

        return transactionRepository.save(transaction);
    }
}