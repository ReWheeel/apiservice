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
                .user(UserMapper.mapToDTO(transaction.getUser()))
                .reward(RewardMapper.mapToDTO(transaction.getReward()))
                .build();
    }
    public static Transaction mapToEntity(TransactionDTO transactionDTO) {
        return Transaction.builder()
                .uuid(transactionDTO.getUuid())
                .description(transactionDTO.getDescription())
                .points(transactionDTO.getPoints())
                .build();
    }

    public static Transaction mapToUpdateEntity(TransactionDTO transactionDTO, Transaction transaction) {
        transaction.setUuid(transactionDTO.getUuid() != null ? transactionDTO.getUuid() : transaction.getUuid());
        transaction.setDescription(transactionDTO.getDescription() != null ? transactionDTO.getDescription() : transaction.getDescription());
        transaction.setPoints(transactionDTO.getPoints() != null ? transactionDTO.getPoints() : transaction.getPoints());
        transaction.setUser(transactionDTO.getUser() != null ? UserMapper.mapToEntity(transactionDTO.getUser()) : transaction.getUser());
        transaction.setReward(transactionDTO.getReward() != null ? RewardMapper.mapToEntity(transactionDTO.getReward()) : transaction.getReward());
        return transaction;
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
