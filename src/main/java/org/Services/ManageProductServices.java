package org.Services;

import org.Model.ProductModel;

public interface ManageProductServices {
	public boolean addProduct(ProductModel productModel);
	public boolean updateProductPrice(int pId,double newPrice);
	public boolean deleteProduct(int pId);
	public boolean updateStock(int pId,int stock);
	public void viewAllProduct();
}
