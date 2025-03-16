package com.rewheel.apiservice.mapper;

import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.entity.Transaction;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class TransactionMapper {
//    public static TransactionDTO mapToDTO(Transaction transaction) {
//        return TransactionDTO.builder()
//                .uuid(transaction.getUuid())
//                .description(transaction.getDescription())
//                .points(transaction.getPoints())
//                .user(UserMapper.mapToDTO(transaction.getUser().getUuid()))
//                .reward(RewardMapper.mapToDTO(transaction.getReward().getUuid()))
//                .build();
//    }
}
