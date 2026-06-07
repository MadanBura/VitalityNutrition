package com.vitality.nutrition.repository;

import com.vitality.nutrition.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface FoodRepository extends JpaRepository<FoodItem, Long> {
    List<FoodItem> findByNameContainingIgnoreCase(String query);
    Optional<FoodItem> findByBarcode(String barcode);
}
