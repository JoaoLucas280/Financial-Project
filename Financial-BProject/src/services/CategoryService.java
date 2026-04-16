package services;

import entities.Category;
import enum_entities.TransactionType;

import java.util.ArrayList;
import java.util.List;

public class CategoryService {

    List<Category> categories = new ArrayList<>();

    private Integer categoryCountId = 1;



    public void addCategory(Category category){
        if (category == null){
            throw new IllegalArgumentException("Categoria Nula");
        }
        for (Category c : categories){
            if (c.getName().trim().equalsIgnoreCase(category.getName().trim()) && c.getType() == category.getType()){
                throw new IllegalArgumentException("Nome e Tipo já existente");
            }

        }
        category.setId(categoryCountId);
        categoryCountId++;
        categories.add(category);
    }

    public Category getCategoryById(Integer categoryId) {
        if (categoryId == null){
            throw new IllegalArgumentException("Id nulo");
        }
        for (Category c : categories){
            if (c.getId().equals(categoryId)){
                return c;
            }
        }
        return null;
    }

    public List<Category> listActiveCategories() {
        List<Category> activeCategories = new ArrayList<>();
        for (Category c : categories){
            if (c.isActive()){
                activeCategories.add(c);
            }
        }
        return activeCategories;
    }
    public List<Category> listDesactivatedCategories() {
        List<Category> desactivatedCategories = new ArrayList<>();
        for (Category c : categories){
            if (!c.isActive()){
                desactivatedCategories.add(c);
            }
        }
        return desactivatedCategories;
    }

    public List<Category> listCategories() {
        List <Category> allCategories = new ArrayList<>();
        for (Category c : categories){
            allCategories.add(c);
        }
        return allCategories;
    }

    public List <Category> listCategoriesByType(TransactionType transactionType) {
        List<Category> listCategoryByType = new ArrayList<>();
        if (transactionType == null){
            throw new IllegalArgumentException("Tipo nulo");
        }
        for  (Category c : categories){
            if (c.getType() == transactionType){
                listCategoryByType.add(c);
            }
        }
        return listCategoryByType;
    }

    public void updateCategory(Category category) {
        if (category == null || category.getId() == null){
            throw new IllegalArgumentException("Id ou categoria nulo");
        }
        Category categoryExisting =  getCategoryById(category.getId());
        if (categoryExisting == null){
            throw new IllegalArgumentException("Categoria não encontrada");
        }
        for  (Category c : categories) {
            if (!c.getId().equals(category.getId())) {
                if (c.getName().trim().equalsIgnoreCase(category.getName().trim())
                        && c.getType() == category.getType()) {
                    throw new IllegalArgumentException("Categoria já existente");
                }
            }
        }
            categoryExisting.setName(category.getName());
            categoryExisting.setType(category.getType());

    }

    public void desactivateCategory(Integer categoryId) {
        if (categoryId == null) {
            throw new IllegalArgumentException("Id nulo");
        }
        Category categoryExisting = getCategoryById(categoryId);
        if (categoryExisting == null) {
            throw new IllegalArgumentException("Categoria não encontrada");
        }
        if (!categoryExisting.isActive()) {
            throw new IllegalArgumentException("Categoria já desativada");
        }
        categoryExisting.setActive(false);
    }
    public void activateCategory(Integer categoryId) {
        if (categoryId == null) {
            throw new IllegalArgumentException("Id nulo");
        }
        Category categoryExisting = getCategoryById(categoryId);
        if (categoryExisting == null) {
            throw new IllegalArgumentException("Categoria não encontrada");
        }
        if (categoryExisting.isActive()) {
            throw new IllegalArgumentException("Categoria já ativa");
        }
        categoryExisting.setActive(true);
    }
}
