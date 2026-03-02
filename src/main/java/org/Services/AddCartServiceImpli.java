package org.Services;

import org.Model.CartModel;
import org.repository.*;
public class AddCartServiceImpli implements AddCartService{
	Add_CartRepo addcart=new Add_CartRepoImpli();
	@Override
	public boolean addToCart(CartModel cartModel) {
		return addcart.addToCart(cartModel);
	}
	@Override
	public void viewCart(int userId) {
		addcart.viewCart(userId);
		
	}
	@Override
	public boolean removeProduct(int cart_Id) {
		
		return addcart.removeProduct(cart_Id);
	}

}
