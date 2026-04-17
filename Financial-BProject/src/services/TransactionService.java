package services;

import entities.Category;
import entities.Transaction;
import enum_entities.TransactionOrder;
import enum_entities.TransactionType;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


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

    public List<Transaction> filterTransactions(TransactionType type, Category category, LocalDateTime startDate, LocalDateTime endDate, TransactionOrder order) {
        List<Transaction> filteredTransactions = new ArrayList<>();
        if (startDate != null && endDate != null) {
            if (startDate.isAfter(endDate)) {
                throw new IllegalArgumentException("A data inicial não pode ser após a final!");
            }
        }
        for (Transaction t : transactions) {
            if (type != null && t.getType() != type) {
                continue;
            }
            if (category != null && t.getCategory().getId() != category.getId()) {
                continue;
            }
            if (startDate != null && t.getTransactionDate().isBefore(startDate)) {
                continue;
            }
            if (endDate != null && t.getTransactionDate().isAfter(endDate)) {
                continue;
            }
            filteredTransactions.add(t);
        }
            if (order != null) {
                switch (order) {

                    case DATE_ASC :
                        filteredTransactions.sort((t1, t2) -> t1.getTransactionDate().compareTo(t2.getTransactionDate()));
                        break;

                    case DATE_DESC :
                        filteredTransactions.sort((t1, t2) -> t2.getTransactionDate().compareTo(t1.getTransactionDate()));
                        break;

                    case AMOUNT_ASC :
                        filteredTransactions.sort((t1, t2) -> t1.getAmount().compareTo(t2.getAmount()));
                        break;

                    case AMOUNT_DESC :
                        filteredTransactions.sort((t1, t2) -> t2.getAmount().compareTo(t1.getAmount()));
                        break;
                }
            }

        return  filteredTransactions;
    }

    public Map<Category, Double> totalByCategory() {
        Map<Category, Double> totalByCategory = new HashMap<>();
        Category category;
        Double amount;
        for (Transaction t : transactions) {
            category = t.getCategory();
            amount = t.getAmount();
            if(t.getType() == TransactionType.EXPENSE){
                amount = amount * -1;
            }
            if (!totalByCategory.containsKey(category)) {
                totalByCategory.put(category, amount);
            }else if (totalByCategory.containsKey(category)) {
                totalByCategory.put(category, totalByCategory.get(category) + amount);
            }
        }
        return totalByCategory;
    }

    public Map<Category, Double> totalByCategoryWithFilter(TransactionType type, Category category, LocalDateTime startDate, LocalDateTime endDate, TransactionOrder order){
        List<Transaction> filteredTransactions = filterTransactions(type, category, startDate, endDate, order);
        Map<Category, Double> totalByCategoryFiltered = new HashMap<>();
        for (Transaction t : filteredTransactions) {
            Category categoryMap  = t.getCategory();
            Double amount = t.getAmount();
            if(t.getType() == TransactionType.EXPENSE){
                amount = amount * -1;
            }
            if (!totalByCategoryFiltered.containsKey(categoryMap)) {
               totalByCategoryFiltered.put(categoryMap, amount);
            }else{
                totalByCategoryFiltered.put(categoryMap, totalByCategoryFiltered.get(categoryMap) + amount);
            }
        }
        return totalByCategoryFiltered;
    }

    public Category getCategoryWithMostExpenses(TransactionType type, Category category,
                                                LocalDateTime startDate, LocalDateTime endDate,
                                                TransactionOrder order) {
        Map<Category, Double> totals = totalByCategoryWithFilter(type, category, startDate, endDate, order);

        if (totals.isEmpty()) {
            return null;
        }

}
