package com.rewheel.apiservice.controllers;

import com.rewheel.apiservice.config.Access;
import org.springframework.security.access.prepost.PreAuthorize;
import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

import static com.rewheel.apiservice.common.ApiConstant.TRANSACTION_BASE_PATH;

@RestController
@RequiredArgsConstructor
@RequestMapping(TRANSACTION_BASE_PATH)
public class TransactionController {
    private final TransactionService transactionService;

    @PostMapping("/{uuid}/{rewardUuid}")
    @PreAuthorize(Access.SELF)
    public ResponseEntity<TransactionDTO> createTransaction(@RequestBody TransactionDTO transactionDTO, @PathVariable UUID uuid, @PathVariable UUID rewardUuid) {
        TransactionDTO createdTransaction = transactionService.createTransaction(transactionDTO, uuid, rewardUuid);
        return new ResponseEntity<>(createdTransaction, HttpStatus.CREATED);
    }

    @GetMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<TransactionDTO> getTransactionByUUID(@PathVariable UUID uuid) {
        TransactionDTO transaction = transactionService.getTransactionByUUID(uuid);
        return ResponseEntity.ok(transaction);
    }

    @PutMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<TransactionDTO> updateTransaction(@RequestBody TransactionDTO transactionDTO, @PathVariable UUID uuid) {
        TransactionDTO updatedTransaction = transactionService.updateTransaction(transactionDTO, uuid);
        return ResponseEntity.ok(updatedTransaction);
    }

    @DeleteMapping("/{uuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<String> deleteTransaction(@PathVariable UUID uuid) {
        String message = transactionService.deleteTransaction(uuid);
        return ResponseEntity.ok(message);
    }

    @GetMapping("/user/{userUuid}")
    @PreAuthorize(Access.SELF_USER)
    public ResponseEntity<List<TransactionDTO>> getTransactionByUserUUID(@PathVariable UUID userUuid) {
        List<TransactionDTO> transactions = transactionService.getTransactionByUserUUID(userUuid);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/reward/{rewardUuid}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<List<TransactionDTO>> getTransactionByRewardUUID(@PathVariable UUID rewardUuid) {
        List<TransactionDTO> transactions = transactionService.getTransactionByRewardUUID(rewardUuid);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/user/{userUuid}/reward/{rewardUuid}")
    @PreAuthorize(Access.SELF_USER)
    public ResponseEntity<TransactionDTO> getTransactionByUserAndRewardUUID(@PathVariable UUID userUuid, @PathVariable UUID rewardUuid) {
        TransactionDTO transaction = transactionService.getTransactionByUserAndRewardUUID(userUuid, rewardUuid);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/all")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<TransactionDTO>> getAllTransactions(@RequestParam(defaultValue = "0") int page) {
        Page<TransactionDTO> transactions = transactionService.getAllTransactions(page);
        return ResponseEntity.ok(transactions);
    }
    @GetMapping("/points/{points}")
    @PreAuthorize(Access.ADMIN)
    public ResponseEntity<Page<TransactionDTO>> getTransactionByPoints(@PathVariable BigInteger points, @RequestParam(defaultValue = "0") int page) {
        Page<TransactionDTO> transactions = transactionService.getTransactionByPoints(points, page);
        return ResponseEntity.ok(transactions);
    }



}
