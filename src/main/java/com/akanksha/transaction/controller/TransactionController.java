package com.akanksha.transaction.controller;

import com.akanksha.transaction.dto.TransactionRequest;
import com.akanksha.transaction.entity.Transaction;
import com.akanksha.transaction.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

//    @PostMapping
  //  public Transaction createTransaction(@RequestBody Transaction transaction) {
    //    return service.saveTransaction(transaction);
    //}
  //

    @GetMapping
    public List<Transaction> getAllTransactions() {
        return service.getAllTransactions();
    }
    
    @GetMapping("/status/{status}")
    public List<Transaction> getByStatus(@PathVariable String status) {
        return service.getTransactionsByStatus(status);
    }
    
    @PostMapping
    public Transaction createTransaction(@RequestBody TransactionRequest request) {

        Transaction transaction = new Transaction();
        transaction.setSender(request.getSender());
        transaction.setReceiver(request.getReceiver());
        transaction.setAmount(request.getAmount());

        return service.saveTransaction(transaction);
    }
}