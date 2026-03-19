package com.akanksha.transaction.service;

import com.akanksha.transaction.entity.Transaction;
import com.akanksha.transaction.exception.TransactionException;
import com.akanksha.transaction.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    private static final Logger logger = LoggerFactory.getLogger(TransactionService.class);

    public Transaction saveTransaction(Transaction transaction) {

        logger.info("Received transaction request");

        if (transaction.getAmount() <= 0) {
            logger.error("Invalid amount: {}", transaction.getAmount());
            throw new TransactionException("Amount must be greater than zero");
        }

        logger.info("Processing transaction from {} to {} with amount {}",
                transaction.getSender(),
                transaction.getReceiver(),
                transaction.getAmount());

        transaction.setTransactionTime(LocalDateTime.now());

        if (transaction.getAmount() > 10000) {
            logger.warn("High value transaction detected: {}", transaction.getAmount());
            transaction.setStatus("FRAUD");

        } else if (transaction.getSender().equalsIgnoreCase(transaction.getReceiver())) {
            logger.warn("Sender and receiver are same: {}", transaction.getSender());
            transaction.setStatus("FRAUD");

        } else if (transaction.getAmount() > 5000) {
            logger.info("Transaction marked as REVIEW");
            transaction.setStatus("REVIEW");

        } else {
            logger.info("Transaction marked as SUCCESS");
            transaction.setStatus("SUCCESS");
        }

        logger.info("Saving transaction to database");

        return repository.save(transaction);
    }

    public List<Transaction> getAllTransactions() {
        logger.info("Fetching all transactions");
        return repository.findAll();
    }

    public List<Transaction> getTransactionsByStatus(String status) {
        logger.info("Fetching transactions with status: {}", status);
        return repository.findByStatus(status);
    }
}