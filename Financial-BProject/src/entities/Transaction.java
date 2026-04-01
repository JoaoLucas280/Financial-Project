package entities;

import enum_entities.TransactionStatus;
import enum_entities.TransactionType;

import java.time.LocalDateTime;

public class Transaction {

    private Integer id;
    private Double amount;
    private Category category;
    private TransactionStatus status;
    private TransactionType type;
    private String description;
    private String observation;
    private LocalDateTime transactionDate;

    public Transaction(Double amount, Category category, TransactionType type, LocalDateTime transactionDate) {
        if(amount == null){
            throw new IllegalArgumentException("Valor Não Informado");
        }
        if (amount < 0){
            throw new IllegalArgumentException("Valor Negativo!");
        }
        this.amount = amount;

        if (category == null){
            throw new IllegalArgumentException("Categoria Não Informada");
        }
        this.category = category;

        if (type == null){
            throw new IllegalArgumentException("Tipo Não Informado");
        }
        this.type = type;

        if (transactionDate == null){
            throw new IllegalArgumentException("Data Não Informada");
        }
        this.transactionDate = transactionDate;
    }



    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Valor Inválido");
        }
        this.amount = amount;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("Categoria Inválida");
        }
        this.category = category;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        if (type == null) {
            throw new IllegalArgumentException("Tipo de transação Inválida");
        }
        this.type = type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Status Inválido");
        }
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        if (transactionDate == null) {
            throw new IllegalArgumentException("Data Inválida");
        }
        this.transactionDate = transactionDate;
    }
}