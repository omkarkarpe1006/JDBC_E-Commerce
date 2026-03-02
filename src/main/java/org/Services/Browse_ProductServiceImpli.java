package org.Services;

import org.repository.*;

public class Browse_ProductServiceImpli implements Browse_ProductService{
	Browse_ProductRepo browseProduct=new Browse_ProductRepoImpli();
	@Override
	public void BrowerByCategory(String cName) {
		browseProduct.BrowerByCategory(cName);
	}

	@Override
	public void BrowseByProduct(String pName) {
		 browseProduct.BrowseByProduct(pName);
	}

}
