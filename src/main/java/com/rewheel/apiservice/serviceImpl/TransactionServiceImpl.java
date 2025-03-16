package com.rewheel.apiservice.serviceImpl;

import com.rewheel.apiservice.dto.TransactionDTO;
import com.rewheel.apiservice.entity.Transaction;
import com.rewheel.apiservice.exception.ResourceNotFound;
import com.rewheel.apiservice.mapper.TransactionMapper;
import com.rewheel.apiservice.repository.TransactionRepository;
import com.rewheel.apiservice.service.TransactionService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionRepository transactionRepository;
    @Override
    public TransactionDTO createTransaction(TransactionDTO transactionDTO) {
        Transaction transaction = TransactionMapper.mapToEntity(transactionDTO);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return TransactionMapper.mapToDTO(savedTransaction);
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
        transaction = TransactionMapper.mapToEntity(transactionDTO);
        Transaction savedTransaction = transactionRepository.save(transaction);
        return TransactionMapper.mapToDTO(savedTransaction);
    }

    @Override
    public String deleteTransaction(UUID uuid) {
        Transaction transaction = transactionRepository.findByUuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
        transactionRepository.delete(transaction);
        return "The transaction with UUID: " + uuid +" transaction: " + transaction +" has been deleted";
    }

    @Override
    public List<TransactionDTO> getTransactionByUserUUID(UUID uuid) {
        List<Transaction> transaction = transactionRepository.findAllByUser_Uuid(uuid).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with UUID: " + uuid)
        );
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
    public Page<TransactionDTO> getAllTransactions(int page) {
        int size = 10;
        Page<Transaction> transactions = transactionRepository.findAllTransactions(PageRequest.of(page, size));
        if (transactions != null) {
            return transactions.map(TransactionMapper::mapToDTO);
        }
        return null;
    }

    @Override
    public List<TransactionDTO> searchTransaction(String search) {

        List <Transaction> transactions = transactionRepository.search(search).orElseThrow(
                () -> new ResourceNotFound("Transaction not found with search: " + search)
        );
        return TransactionMapper.mapListToDTO(transactions);
    }
}
