package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {
	
	void addMenu(Menu menu);

    Menu getMenu(int menuId);

    List<Menu> getMenusByRestaurantId(int restaurantId);

    List<Menu> getAllMenus();

    void updateMenu(Menu menu);

    void deleteMenu(int menuId);

}
