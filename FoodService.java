package com.example.fooddonation.service;

import com.example.fooddonation.model.Food;
import com.example.fooddonation.model.User;
import com.example.fooddonation.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodService {

    @Autowired
    private FoodRepository foodRepository;

    // Donor posts food
    public Food postFood(Food food) {
        food.setStatus(Food.Status.AVAILABLE);
        return foodRepository.save(food);
    }

    // Receiver books food
    public boolean bookFood(Long foodId, User receiver) {
        Optional<Food> foodOpt = foodRepository.findById(foodId);
        if (foodOpt.isPresent() && foodOpt.get().getStatus() == Food.Status.AVAILABLE) {
            Food food = foodOpt.get();
            food.setStatus(Food.Status.BOOKED);
            food.setReceiver(receiver);
            foodRepository.save(food);
            return true;
        }
        return false;
    }

    // List all available food
    public List<Food> getAvailableFood() {
        return foodRepository.findByStatus(Food.Status.AVAILABLE);
    }

    // List foods posted by a donor
    public List<Food> getFoodsByDonor(User donor) {
        return foodRepository.findByDonor(donor);
    }
}
