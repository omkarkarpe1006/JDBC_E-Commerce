package org.Services;

import org.Model.*;

public interface AddCartService {
	public boolean addToCart(CartModel cartModel);
	public void viewCart(int userId);
	public boolean removeProduct(int cart_Id);
}
