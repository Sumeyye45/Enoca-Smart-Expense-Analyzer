package repository;

import model.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileTransactionRepository implements TransactionRepository {

    private static final String FILE = "transactions.db";
    private List<Transaction> cache;

    public FileTransactionRepository() {
        cache = load();
    }

    @Override
    public void save(Transaction t) {
        cache.add(t);
        persist();
    }

    @Override
    public List<Transaction> findAll() {
        return cache;
    }

    @Override
    public void delete(String id) {
        cache.removeIf(t -> t.getId().equals(id));
        persist();
    }

    private void persist() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE))) {
            oos.writeObject(cache);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private List<Transaction> load() {
        File f = new File(FILE);
        if (!f.exists()) return new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE))) {
            return (List<Transaction>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}