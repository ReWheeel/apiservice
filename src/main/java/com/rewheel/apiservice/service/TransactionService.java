package com.rewheel.apiservice.service;

import com.rewheel.apiservice.dto.TransactionDTO;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;

public interface TransactionService {
    TransactionDTO createTransaction(TransactionDTO transactionDTO, UUID user_uuid, UUID reward_uuid);

    TransactionDTO getTransactionByUUID(UUID uuid);
    TransactionDTO updateTransaction(TransactionDTO transactionDTO, UUID uuid);
    String deleteTransaction(UUID uuid);

    List<TransactionDTO> getTransactionByUserUUID(UUID uuid);
    List<TransactionDTO> getTransactionByRewardUUID(UUID uuid);
    TransactionDTO getTransactionByUserAndRewardUUID(UUID user_uuid, UUID reward_uuid);

    Page<TransactionDTO> getTransactionByPoints(BigInteger points, int page);

   Page<TransactionDTO> getAllTransactions(int page);
}
