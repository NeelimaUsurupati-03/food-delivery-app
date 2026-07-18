package com.food.DAO;

import java.util.List;
import com.food.Model.Restaurant;

public interface RestaurantDAO {

	void addRestaurant(Restaurant restaurant);
	void updateRestaurant(Restaurant restaurant);
	Restaurant getRestaurant(int restaurantID);
	void deleteRestaurant(int restaurantID);
	List<Restaurant> getAllRestaurants();
	List<Restaurant> searchRestaurants(String keyword); // <-- IDI ADD CHEY
}