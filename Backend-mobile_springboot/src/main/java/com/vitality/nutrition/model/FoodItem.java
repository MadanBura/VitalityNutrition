package com.vitality.nutrition.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "food_items")
public class FoodItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String category; // e.g. "Produce", "Dairy", "Pantry", "Protein"
    private Integer calories;
    private Integer proteinGrams;
    private Integer carbGrams;
    private Integer fatGrams;

    @Column(unique = true)
    private String barcode; // For barcode scanning integration

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "food_allergens", joinColumns = @JoinColumn(name = "food_item_id"))
    @Column(name = "allergen_name")
    private List<String> allergens = new ArrayList<>();

    public FoodItem() {}

    public FoodItem(String name, String category, Integer calories, Integer proteinGrams, Integer carbGrams, Integer fatGrams, String barcode) {
        this.name = name;
        this.category = category;
        this.calories = calories;
        this.proteinGrams = proteinGrams;
        this.carbGrams = carbGrams;
        this.fatGrams = fatGrams;
        this.barcode = barcode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getCalories() {
        return calories;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
    }

    public Integer getProteinGrams() {
        return proteinGrams;
    }

    public void setProteinGrams(Integer proteinGrams) {
        this.proteinGrams = proteinGrams;
    }

    public Integer getCarbGrams() {
        return carbGrams;
    }

    public void setCarbGrams(Integer carbGrams) {
        this.carbGrams = carbGrams;
    }

    public Integer getFatGrams() {
        return fatGrams;
    }

    public void setFatGrams(Integer fatGrams) {
        this.fatGrams = fatGrams;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public List<String> getAllergens() {
        return allergens;
    }

    public void setAllergens(List<String> allergens) {
        this.allergens = allergens;
    }
}
