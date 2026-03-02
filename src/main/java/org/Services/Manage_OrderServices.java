package org.Services;

public interface Manage_OrderServices {
	public void viewAllOrder();
	public boolean changeOrderStatus(String status,int o_Id);
}
