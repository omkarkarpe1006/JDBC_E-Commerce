package org.repository;

import org.DBIntialize.*;

public class Browse_ProductRepoImpli extends DBIntialize implements Browse_ProductRepo{

	@Override
	public void BrowerByCategory(String cName) {
		try {
			stmt = conn.prepareStatement(
				    "SELECT p.product_id, p.product_name, p.price " +
				    "FROM product p " +
				    "JOIN category c ON p.category_id = c.category_id " +
				    "WHERE c.category_name = ?"
				);
			stmt.setString(1,cName);
			rs=stmt.executeQuery();
			System.out.println("||\tproduct_id\t||\tproduct_name\t||\tprice\t||");
			while(rs.next())
			{
				System.out.println("||\t"+rs.getInt("product_id")
				+"\t||\t"+rs.getString("product_name")+"\t||\t"
				+rs.getInt("price"));
			}
		}catch(Exception er)
		{
			System.out.println(er);
		}
	}

	@Override
	public void BrowseByProduct(String pname ) {
		try {
			stmt=conn.prepareStatement("select product_id,product_name,price from "
					+ "product where product_name=?");
			stmt.setString(1, pname);
			rs=stmt.executeQuery();
			System.out.println("||\tproduct_id\t||\tproduct_name\t||\tprice\t||");
			while(rs.next())
			{
				System.out.println("||\t"+rs.getInt("product_id")
				+"\t\t||\t"+rs.getString("product_name")+"\t||\t"
				+rs.getInt("price")+"\t||");
			}
		}catch(Exception er)
		{
			System.out.println(er);
		}
	}

}
