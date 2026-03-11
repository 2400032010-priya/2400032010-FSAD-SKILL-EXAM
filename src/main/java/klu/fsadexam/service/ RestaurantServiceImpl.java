package klu.fsadexam.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import klu.fsadexam.Restaurant;
import klu.fsadexam.repository.RestaurantRepository;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    @Autowired
    private RestaurantRepository repo;

    @Override
    public List<Restaurant> getAllRestaurants() {
        return repo.findAll();
    }

    @Override
    public Restaurant saveRestaurant(Restaurant restaurant) {
        return repo.save(restaurant);
    }
}

