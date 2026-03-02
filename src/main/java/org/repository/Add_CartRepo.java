package org.repository;

import org.Model.CartModel;

public interface Add_CartRepo {
	public boolean addToCart(CartModel cartModel);
	public void viewCart(int user_id);
	public boolean removeProduct(int cart_Id);
}
