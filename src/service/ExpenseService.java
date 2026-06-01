package service;

import model.*;
import repository.TransactionRepository;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class ExpenseService {

    private final TransactionRepository repo;

    public ExpenseService(TransactionRepository repo) {
        this.repo = repo;
    }

    public void add(Transaction t) {
        repo.save(t);
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    // ----------------------
    // 🔥 BASIC ANALYTICS
    // ----------------------

    public double totalIncome() {
        return repo.findAll().stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double totalExpense() {
        return repo.findAll().stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double balance() {
        return totalIncome() - totalExpense();
    }

    // ----------------------
    // 📊 CATEGORY ANALYSIS
    // ----------------------

    public Map<Category, Double> categoryTotals() {
        Map<Category, Double> map = new HashMap<>();

        repo.findAll().stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .forEach(t ->
                        map.put(t.getCategory(),
                                map.getOrDefault(t.getCategory(), 0.0) + t.getAmount())
                );

        return map;
    }

    public Category topCategory() {
        return categoryTotals().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(Category.DIGER);
    }

    // ----------------------
    // 📈 TREND ANALYSIS
    // ----------------------

    public Map<LocalDate, Double> dailyExpense() {
        Map<LocalDate, Double> map = new TreeMap<>();

        repo.findAll().stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .forEach(t ->
                        map.put(t.getDate(),
                                map.getOrDefault(t.getDate(), 0.0) + t.getAmount())
                );

        return map;
    }

    // ----------------------
    // 🧠 SMART ANALYSIS (RULE ENGINE)
    // ----------------------

    public String smartInsight() {

        double expense = totalExpense();
        double income = totalIncome();

        if (expense > income) {
            return "⚠ Gelirden fazla harcama yapıyorsun, bütçe riski var.";
        }

        if (categoryTotals().getOrDefault(Category.TEKNOLOJI, 0.0) > expense * 0.4) {
            return "💻 Teknoloji harcamaları çok yüksek (%40+).";
        }

        if (topCategory() == Category.MARKET) {
            return "🛒 Market harcamaları baskın kategori.";
        }

        return "✅ Harcamalar dengeli görünüyor.";
    }
}