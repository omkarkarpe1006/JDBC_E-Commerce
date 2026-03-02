package org.repository;

public interface Manage_OrderRepo {
	public void viewAllOrder();
	public boolean changeOrderStatus(String status,int o_Id);
}
