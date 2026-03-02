package org.repository;

import org.DBIntialize.DBIntialize;
import org.Model.CategoryModel;

public class CategoryRepoImpli extends DBIntialize implements CategoryRepo {
	@Override
	public boolean addCategory(CategoryModel catModel) {
		String CatName=catModel.getCategory_Name();
		boolean flag=false;
		
		try {
			stmt = conn.prepareStatement("insert into category(category_name) values(?)");
			stmt.setString(1, CatName);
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
	public boolean updateCategory(String oldName, String newName) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("update category set category_name=? where category_name=?");
			stmt.setString(1, newName);
			stmt.setString(2, oldName);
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
	public boolean deleteCategory(String delName) {
		boolean flag=false;
		try {
			stmt=conn.prepareStatement("delete from category where category_name=?");
			stmt.setString(1, delName);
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
	public void viewAllCategory() {
		try {
			stmt=conn.prepareStatement("select *from category");
			rs=stmt.executeQuery();
			System.out.println("|| id\t\t || category_Name ||");
			while(rs.next())
			{
				System.out.println("|| "+rs.getInt("category_id")+"\t\t||"+rs.getString("category_name"));
			}
			
		}catch(Exception er)
		{
			System.out.println(er);
		}
		
	}
}
