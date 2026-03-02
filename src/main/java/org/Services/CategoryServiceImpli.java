package org.Services;

import org.Model.CategoryModel;
import org.repository.CategoryRepo;
import org.repository.CategoryRepoImpli;

public class CategoryServiceImpli implements CategoryService{
	
	CategoryRepo catRepo=new CategoryRepoImpli();

	@Override
	public boolean addCategory(CategoryModel catModel) {
		// TODO Auto-generated method stub
		return catRepo.addCategory(catModel);
	}
	@Override
	public boolean updateCategory(String oldName, String newName) {
		// TODO Auto-generated method stub
		return catRepo.updateCategory(oldName, newName);
	}

	@Override
	public boolean deleteCategory(String delName) {
		// TODO Auto-generated method stub
		return catRepo.deleteCategory(delName);
	}

	@Override
	public void viewAllCategory() {
		// TODO Auto-generated method stub
		catRepo.viewAllCategory();
	}

	

}
