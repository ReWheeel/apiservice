package com.rewheel.apiservice.serviceImpl;

import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.entity.Reward;
import com.rewheel.apiservice.entity.Transaction;
import com.rewheel.apiservice.entity.User;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.TransactionMapper;
import com.rewheel.apiservice.repository.RewardRepository;
import com.rewheel.apiservice.repository.TransactionRepository;
import com.rewheel.apiservice.repository.UserRepository;
import com.rewheel.apiservice.service.TransactionService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final RewardRepository rewardRepository;
    @Override
    @Transactional
    public TransactionDTO createTransaction(TransactionDTO transactionDTO, UUID user_uuid, UUID reward_uuid) {
        Reward reward = rewardRepository.findByUuid(reward_uuid).orElseThrow(
                () -> new ResourceNotFound("Reward not found with UUID: " + reward_uuid)
        );
        if (!Boolean.TRUE.equals(reward.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "This reward is not available");
        }
        if (transactionRepository.existsByUserUuidAndRewardUuid(user_uuid, reward_uuid)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You already redeemed this reward");
        }
        // The price always comes from the reward
        if (userRepository.spendPoints(user_uuid, reward.getPoints()) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "You do not have enough points");
        }

        Transaction transaction = Transaction.builder()
                .description(transactionDTO.getDescription())
                .points(reward.getPoints())
                .user(userRepository.getReferenceById(user_uuid))
                .reward(rewardRepository.getReferenceById(reward_uuid))
                .build();
        return TransactionMapper.mapToDTO(transactionRepository.save(transaction));
    }

    @Override
    public TransactionDTO getTransactionByUUID(UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
        return TransactionMapper.mapToDTO(transaction);
    }

    @Override
    public TransactionDTO updateTransaction(TransactionDTO transactionDTO, UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
        transaction = TransactionMapper.mapToUpdateEntity(transactionDTO, transaction);
        return TransactionMapper.mapToDTO(transactionRepository.save(transaction));
    }

    @Override
    public String deleteTransaction(UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
        transactionRepository.delete(transaction);
        return "The transaction with UUID: " + uuid +" has been deleted";
    }

    @Override
    public List<TransactionDTO> getTransactionByUserUUID(UUID uuid) {
        List<Transaction> transaction = transactionRepository.findAllByUser_Uuid(uuid);
        return TransactionMapper.mapListToDTO(transaction);
    }

    @Override
    public List<TransactionDTO> getTransactionByRewardUUID(UUID uuid) {

        List<Transaction> transaction = transactionRepository.findAllByRewardUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
        return TransactionMapper.mapListToDTO(transaction);
    }

    @Override
    public TransactionDTO getTransactionByUserAndRewardUUID(UUID user_uuid, UUID reward_uuid) {
        Transaction transaction = transactionRepository.findByUserUuidAndRewardUuid(user_uuid, reward_uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + user_uuid)
        );
        return TransactionMapper.mapToDTO(transaction);
    }

    @Override
    public Page<TransactionDTO> getTransactionByPoints(BigInteger points, int page) {
        int size = 10;
        Page<Transaction> transactions = transactionRepository.findAllByPoints(points, PageRequest.of(page, size));
        return transactions.map(TransactionMapper::mapToDTO);
    }

    @Override
    public Page<TransactionDTO> getAllTransactions(int page) {
        int size = 10;
        Page<Transaction> transactions = transactionRepository.findAll(PageRequest.of(page, size));
        return transactions.map(TransactionMapper::mapToDTO);
    }


}
