package com.vitality.nutrition.controller;

import com.vitality.nutrition.model.FoodItem;
import com.vitality.nutrition.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/search")
    public ResponseEntity<List<FoodItem>> searchFood(@RequestParam("query") String query) {
        List<FoodItem> results = foodService.searchFood(query);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/scan/{barcode}")
    public ResponseEntity<FoodItem> scanBarcode(@PathVariable("barcode") String barcode) {
        return foodService.scanBarcode(barcode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
