package org.repository;

import org.Model.*;
public interface ManageProductRepo {
	public boolean addProduct(ProductModel productModel);
	public boolean updateProductPrice(int pId,double newPrice);
	public boolean deleteProduct(int pId);
	public boolean updateStock(int pId,int stock);
	public void viewAllProduct();
}
