package org.repository;

import org.DBIntialize.DBIntialize;

public class Manage_OrderRepoImpli extends DBIntialize implements Manage_OrderRepo{

	@Override
	public void viewAllOrder() {
		try {
			stmt =conn.prepareStatement("select * from Order");
			rs=stmt.executeQuery();
			System.out.println("||\t Order_id \t||\t user_id \t||\t Total_Amount \t"
					+ "||\t paymrnt_type \t||\tstatus\t||");
			while(rs.next())
			{
				System.out.println("|| \t "+rs.getInt("order_id")+"\t|| "
						+ "\t"+rs.getInt("user_id")+"\t||\t"
								+ rs.getDouble("Total_amount")+"\t||\t"
								+rs.getString("payment_type")+"\t||\t"
								+rs.getString("status")+"\t||");
			}
		}catch(Exception er)
		{
			System.out.println(er);
		}
	}

	@Override
	public boolean changeOrderStatus(String status,int o_Id) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("update order set status=? where order_id=?");
			stmt.setString(1, status);
			stmt.setInt(2, o_Id);
			int rs=stmt.executeUpdate();
			if(rs>0)
				flag=true;
		}catch(Exception er)
		{
			System.out.println(er);
		}
		return flag;
	}

}
