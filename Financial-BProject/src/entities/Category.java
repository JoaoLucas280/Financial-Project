package entities;

import enum_entities.TransactionType;

public class Category {

    private Integer id;
    private String name;
    private boolean active = true;
    private TransactionType type;

    public Category(String name, TransactionType type) {

        if  (name == null) {
            throw new IllegalArgumentException("Nome não informado");
        }
        if (name.trim().isEmpty()) {
            throw new IllegalArgumentException("Espaço 'Nome' vazio");
        }
        this.name = name.trim();
        if (type == null) {
            throw new IllegalArgumentException("Tipo não informado");
        }
        this.type = type;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        if(this.id != null){
            throw new IllegalArgumentException("Esse ID já existe!");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null){
            throw new IllegalArgumentException("Nome não informado");
        }
        if(name.trim().isEmpty()){
            throw new IllegalArgumentException("Espaço 'Nome' vazio");
        }
        this.name = name.trim();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        if  (type == null) {
            throw new IllegalArgumentException("Tipo não informado");
        }
        this.type = type;
    }
}