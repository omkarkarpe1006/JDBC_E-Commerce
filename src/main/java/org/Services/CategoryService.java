package org.Services;

import org.Model.CategoryModel;

public interface CategoryService {
	public boolean addCategory(CategoryModel catModel);
	public boolean updateCategory(String oldName,String newName);
	public boolean deleteCategory(String delName);
	public void viewAllCategory();
}
