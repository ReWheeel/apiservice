package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.entity.Transaction;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TransactionMapper {
    public static TransactionDTO mapToDTO(Transaction transaction) {
        return TransactionDTO.builder()
                .uuid(transaction.getUuid())
                .description(transaction.getDescription())
                .points(transaction.getPoints())
                .user_uuid(transaction.getUser().getUuid())
                .transaction_uuid(transaction.getReward().getUuid())
                .build();
    }
    public static Transaction mapToEntity(TransactionDTO transactionDTO) {
        return Transaction.builder()
                .uuid(transactionDTO.getUuid())
                .description(transactionDTO.getDescription())
                .points(transactionDTO.getPoints())
                .build();
    }

    public static List<TransactionDTO> mapListToDTO(List<Transaction> transactions) {
        return transactions.stream()
                .map(TransactionMapper::mapToDTO)
                .collect(Collectors.toList());
    }
    public static List<Transaction> mapToEntity(List<TransactionDTO> transactionDTOs) {
        return transactionDTOs.stream()
                .map(TransactionMapper::mapToEntity)
                .collect(Collectors.toList());
    }

}
