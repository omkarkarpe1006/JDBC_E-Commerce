package org.repository;

import org.DBIntialize.*;
import org.Model.CartModel;

public class Add_CartRepoImpli extends DBIntialize implements Add_CartRepo{

	@Override
	public boolean addToCart(CartModel cartModel) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("insert into cart(user_id, product_id, quantity)"
					+ "VALUES(?,?,?);");
			stmt.setInt(1,cartModel.getUser_id());
			stmt.setInt(2, cartModel.getProduct_id());
			stmt.setInt(3, cartModel.getQuntity());
			int rs=stmt.executeUpdate();
			if(rs>0)
				flag=true;
		}catch(Exception er)
		{
			System.out.println(er);
		}
		return flag;
	}

	@Override
	public void viewCart(int user_id) {
		 try {
			 stmt=conn.prepareStatement("select c.cart_id p.product_name,c.quantity from product p "
			 		+ "join cart c on p.product_id=c.product_id where user_id=?");
			 stmt.setInt(1, user_id);
			 rs=stmt.executeQuery();
			 System.out.println("||\tcart_id\t||\tproduct_name\t||\tquantity");
			 while(rs.next())
			 {
				 System.out.println("||\t"+rs.getInt("cart_id")+"\t||\t"+rs.getString("product_name")+"\t\t||\t"
						 +rs.getInt("quantity")+"\t||");
			 }
		 }catch(Exception er)
		 {
			 System.out.println(er);
		 }
		
	}

	@Override
	public boolean removeProduct(int cart_Id) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("delete from cart where cart_id=?");
			stmt.setInt(1, cart_Id);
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
