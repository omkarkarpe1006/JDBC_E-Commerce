package org.Services;

import org.repository.*;
public class Manage_OrderServiceImpli implements Manage_OrderServices {

	Manage_OrderRepo manageOrder=new Manage_OrderRepoImpli();
	@Override
	public void viewAllOrder() {
		manageOrder.viewAllOrder();
	}

	@Override
	public boolean changeOrderStatus(String status,int o_Id) {
		return manageOrder.changeOrderStatus(status,o_Id);
	}

}
