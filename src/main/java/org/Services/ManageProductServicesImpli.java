package org.Services;

import org.Model.*;
import org.repository.*;

public class ManageProductServicesImpli implements ManageProductServices{
	
	ManageProductRepo manageProduct=new ManageProductRepoImpli();
	@Override
	public boolean addProduct(ProductModel productModel) {
		// TODO Auto-generated method stub
		return manageProduct.addProduct(productModel);
	}

	@Override
	public boolean updateProductPrice(int pId,double newPrice) {
		// TODO Auto-generated method stub
		return manageProduct.updateProductPrice(pId,newPrice);
	}

	@Override
	public boolean deleteProduct(int pId) {
		// TODO Auto-generated method stub
		return manageProduct.deleteProduct(pId);
	}

	@Override
	public boolean updateStock(int pId,int stock) {
		// TODO Auto-generated method stub
		return manageProduct.updateStock(pId,stock);
	}
	@Override
	public void viewAllProduct() {
		// TODO Auto-generated method stub
		manageProduct.viewAllProduct();
	}

}
