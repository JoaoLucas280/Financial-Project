package services;

import entities.Category;
import entities.Transaction;
import enum_entities.TransactionType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TransactionService {

    private List<Transaction> transactions = new ArrayList<>();
    CategoryService categoryService = new CategoryService();

    private Integer transactionCountId = 1;

    public void addTransaction(Transaction transaction) {

        if (transaction == null) {
            throw new IllegalArgumentException("Transação Nula");
        }

        if (transaction.getAmount() == null || transaction.getAmount() < 0) {
            throw new IllegalArgumentException("Quantia Inválida");
        }

        Category category = transaction.getCategory();
        if(category == null || category.getId() == null){
            throw new IllegalArgumentException("Categoria nula");
        }

        //Creating the existingCategory to reduce giant lines of coding.
        Category existingCategory = categoryService.getCategoryById(category.getId());

        if (existingCategory == null || !existingCategory.isActive()) {
            throw new IllegalArgumentException("Categoria não existe ou inativa");
        }

        //Verifying if the type of transaction is the same of the existing category
        if (transaction.getType() != existingCategory.getType()) {
            throw new IllegalArgumentException("Tipos Diferentes");
        }
        transaction.setCategory(existingCategory);

        if(transaction.getTransactionDate() == null) {
            transaction.setTransactionDate(LocalDateTime.now());
        }
        transaction.setId(transactionCountId);
        transactionCountId++;
        transactions.add(transaction);
    }


    public Double getBalance() {
        Double finalAmount = 0.0;
        for (Transaction t : transactions) {
            if (TransactionType.INCOME == t.getType()) {
                finalAmount += t.getAmount();
            }else if (TransactionType.EXPENSE == t.getType()) {
                finalAmount -= t.getAmount();
            }
        }
        return finalAmount;
    }

    public List<Transaction> getTransactionsByType(TransactionType type) {
        List<Transaction> transactionsByType = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.getType() == type) {
                transactionsByType.add(t);
            }
        }
        return transactionsByType;
    }

    public List<Transaction> getTransactionByDate(LocalDateTime initialDate, LocalDateTime endDate) {
        List<Transaction> transactionsByDate = new ArrayList<>();
        for (Transaction t : transactions) {
            if (!t.getTransactionDate().isBefore(initialDate)
                    && !t.getTransactionDate().isAfter(endDate)) {
                transactionsByDate.add(t);
            }
        }
        return transactionsByDate;
    }

    public Double getBalanceBetweenDates(LocalDateTime startDate, LocalDateTime endDate) {
        double balance = 0.0;
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("Data inicial e final são obrigatórias");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Data inicial NÃO pode ser após a data final!");
        }
        for (Transaction t : transactions){
            if (!t.getTransactionDate().isBefore(startDate)
                    && !t.getTransactionDate().isAfter(endDate)){
                if (t.getType() == TransactionType.INCOME) {
                    balance += t.getAmount();
                }else if (t.getType() == TransactionType.EXPENSE) {
                    balance -= t.getAmount();
                }
            }
        }
        return balance;
    }

    public List<Transaction> getTransactionsByFilter(TransactionType type, Category category, LocalDateTime startDate, LocalDateTime endDate) {
        List<Transaction> filterTransactions = new ArrayList<>();
        for (Transaction t : transactions) {

            if (type != null && t.getType() != type){
                continue;
            }

            if (category != null && t.getCategory().getId() != category.getId()){
                continue;
            }

            if (startDate != null && t.getTransactionDate().isBefore(startDate)){
                continue;
            }

            if (endDate != null && t.getTransactionDate().isAfter(endDate)){
                continue;
            }

            filterTransactions.add(t);
        }
        return filterTransactions;
    }

    public List<Transaction> orderTransactionsByDate() {
        List<Transaction> sorted = new ArrayList<>(transactions);
        sorted.sort((t1, t2) -> t1.getTransactionDate().compareTo(t2.getTransactionDate()));
        return sorted;
    }
}
