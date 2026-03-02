package org.repository;
import org.DBIntialize.*;
import org.Model.ProductModel;
public class ManageProductRepoImpli extends DBIntialize implements ManageProductRepo{

	@Override
	public boolean addProduct(ProductModel productModel) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("insert into product(product_name,category_id,price,stock,description) values(?,?,?,?,?)");
			stmt.setString(1,productModel.getProduct_name());
			stmt.setInt(2, productModel.getCategory_id());
			stmt.setDouble(3,productModel.getPrice());
			stmt.setInt(4,productModel.getStock());
			stmt.setString(5,productModel.getDescription());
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
	public boolean updateProductPrice(int pId,double newPrice) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("update product set price=? where product_id=?");
			stmt.setDouble(1, newPrice);
			stmt.setInt(2, pId);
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
	public boolean deleteProduct(int pId) {
		boolean flag=false;
		try
		{
			stmt=conn.prepareStatement("delete from product where product_id=?");
			stmt.setInt(1, pId);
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
	public boolean updateStock(int pId,int stock) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("select stock from product where product_id=?");
			stmt.setInt(1, pId);
			rs=stmt.executeQuery();
			if(rs.next())
			{
				int prevStock=rs.getInt("stock");
					stmt=conn.prepareStatement("update product set stock=? where product_id=?");
					stmt.setInt(1, prevStock+stock);
					stmt.setInt(2, pId);
					int rs=stmt.executeUpdate();
					if(rs>0)
						flag=true;
			}
		}catch(Exception er)
		{
			System.out.println(er);
		}
		return flag;
	}
	@Override
	public void viewAllProduct() {
		
		try {
			stmt=conn.prepareStatement("select p.product_id,p.product_name,c.category_name,"
					+ "p.price,p.stock from product p left join category c on p.category_id=c.category_id;");;
			rs=stmt.executeQuery();
			System.out.println("||\tproduct_id\t||\tproduct_name\t||\t Category_name"
					+ " \t || \t Price \t ||\t Stock \t||");
			while(rs.next())
			{
				System.out.println("||\t"+rs.getString("product_id")+"\t \t||\t"
			+rs.getString("product_name")+"\t \t||\t"+rs.getString("Category_name")
			+"\t ||\t"+rs.getDouble("Price")+"\t ||\t"+rs.getInt("Stock")+"\t||");
			}
		}catch(Exception er)
		{
			System.out.println(er);
		}
		
	}

}
