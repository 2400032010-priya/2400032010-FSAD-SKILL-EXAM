package klu.fsadexam.service;

import java.util.List;
import klu.fsadexam.Restaurant;

public interface RestaurantService {
    List<Restaurant> getAllRestaurants();
    Restaurant saveRestaurant(Restaurant restaurant);
    void deleteRestaurant(Long id);
}

