package klu.fsadexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import klu.fsadexam.Restaurant;

public interface restaurantrepository extends JpaRepository<Restaurant, Long> {
}

