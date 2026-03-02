package org.repository;

import org.DBIntialize.DBIntialize;

public class PlaceOrderRepoImpli extends DBIntialize implements PlaceOrderRepo{

	@Override
	public boolean placeOrder(int user_Id,String payment_type) {
		boolean flag=false;
		try {
			
			
		}catch(Exception er)
		{
			System.out.println(er);
		}
		return flag;
	}

}
