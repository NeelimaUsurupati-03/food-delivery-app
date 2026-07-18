package com.food.DAO;

import java.util.List;

import com.food.Model.Menu;

public interface MenuDAO {

	void addMenu(Menu menu);
	
	void updateMenu(Menu menu);
	
	void deleteMenu(int menuID);
	
	Menu getMenu(int menuID);
	
	List<Menu> getAllMenu();
	
	List<Menu> getMenuByRestaurantID(int restaurantID);
	
	
}
