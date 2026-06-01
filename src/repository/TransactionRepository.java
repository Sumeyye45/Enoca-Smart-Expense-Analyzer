package repository;

import model.Transaction;

import java.util.List;

public interface TransactionRepository {
    void save(Transaction t);
    List<Transaction> findAll();
    void delete(String id);
}