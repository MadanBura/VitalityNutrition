package com.vitality.nutrition.service;

import com.vitality.nutrition.model.FoodItem;
import com.vitality.nutrition.repository.FoodRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @PostConstruct
    public void initDatabase() {
        if (foodRepository.count() == 0) {
            FoodItem avocadoToast = new FoodItem("Avocado Toast", "Produce", 250, 8, 24, 12, "1234567890");
            FoodItem greekYogurt = new FoodItem("Greek Yogurt", "Dairy", 150, 15, 6, 4, "0987654321");
            FoodItem organicTofu = new FoodItem("Organic Tofu", "Protein", 94, 10, 2, 5, "1122334455");
            FoodItem medQuinoaSalad = new FoodItem("Med Quinoa Salad", "Pantry", 450, 14, 52, 18, "5566778899");
            FoodItem wildCaughtSalmon = new FoodItem("Wild-Caught Salmon", "Protein", 360, 38, 0, 22, "2233445566");
            FoodItem organicSpinach = new FoodItem("Organic Spinach", "Produce", 23, 3, 4, 0, "3344556677");
            FoodItem almondMilk = new FoodItem("Almond Milk", "Dairy", 30, 1, 1, 2, "4455667788");

            greekYogurt.setAllergens(Arrays.asList("Dairy"));
            almondMilk.setAllergens(Arrays.asList("Nuts"));

            foodRepository.saveAll(Arrays.asList(
                    avocadoToast, greekYogurt, organicTofu, medQuinoaSalad, wildCaughtSalmon, organicSpinach, almondMilk
            ));
        }
    }

    public List<FoodItem> searchFood(String query) {
        return foodRepository.findByNameContainingIgnoreCase(query);
    }

    public Optional<FoodItem> scanBarcode(String barcode) {
        return foodRepository.findByBarcode(barcode);
    }
}
