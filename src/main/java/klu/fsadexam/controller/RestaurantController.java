package klu.fsadexam.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import klu.fsadexam.Restaurant;
import klu.fsadexam.service.RestaurantService;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService service;

    // GET endpoint to fetch all restaurants
    @GetMapping
    public List<Restaurant> getAll() {
        return service.getAllRestaurants();
    }

    // POST endpoint to save a new restaurant
    @PostMapping
    public Restaurant save(@RequestBody Restaurant restaurant) {
        return service.saveRestaurant(restaurant);
    }
}

