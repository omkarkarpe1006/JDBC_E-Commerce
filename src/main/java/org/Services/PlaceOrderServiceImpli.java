package org.Services;

import org.repository.*;

public class PlaceOrderServiceImpli implements PlaceOrderService {

	PlaceOrderRepo placeOrder=new PlaceOrderRepoImpli();
	
	@Override
	public boolean placeOrder(int user_Id,String payment_type) {
		
		return placeOrder.placeOrder(user_Id, payment_type);
	}

}
