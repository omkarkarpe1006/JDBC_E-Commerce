package org.ClientApp;

import java.util.*;

import org.Model.*;
import org.Services.*;
import org.mindrot.jbcrypt.BCrypt;

public class ClientApp {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		do {
			System.out.println("Wellcome to the Ecommerce Platfrom");
			System.out.println("1:Admin:");
			System.out.println("2:User:");
			System.out.println("3:EXIT:");
			System.out.println("Enter your choice:");
			int ch = sc.nextInt();
			String role = (ch == 1) ? "ADMIN" : "USER";

			System.out.println("=============" + role + "==============");
			System.out.println("1:Login");
			System.out.println("2:Register");
			System.out.println("3:EXIT");
			System.out.println("Enter your login choice :");
			int lch = sc.nextInt();

			UserServiceImpli userValidate = new UserServiceImpli();
			UserModel userModel = new UserModel();
			switch (lch) {
			case 1:
				sc.nextLine();
				System.out.println("Enter the User Mobile:");
				String userMobile = sc.nextLine();
				System.out.println("Enter the User password:");
				String userPassword = sc.nextLine();

				userModel.setUserMobile(userMobile);
				userModel.setPassword(userPassword);
				userModel.setRole(role);
				int user_id = userValidate.validateLogin(userModel);
				if (user_id!=0) {
					if (userModel.getRole().equals("ADMIN")) {
						do {
							System.out.println("==============" + userModel.getRole() + " Dasbored==============");
							System.out.println("1:Manage Categorys");
							System.out.println("2:Manage Products");
							System.out.println("3:Manage Order");
							System.out.println("4:logOut");

							System.out.println("Enter your Choice:");
							int adminCH = sc.nextInt();

							switch (adminCH) {
							case 1:
								do {
									System.out.println("=============MANAGE CATEGORYS=============");
									System.out.println("1:ADD Category:");
									System.out.println("2:Update Category:");
									System.out.println("3:Delete Category:");
									System.out.println("4:View All Category:");
									System.out.println("5:EXIT");
									System.out.println("Enter Your Choice......");
									int adminOpCh = sc.nextInt();

									CategoryServiceImpli catServiceImpli = new CategoryServiceImpli();
									CategoryModel catModel = new CategoryModel();
									switch (adminOpCh) {
									case 1:
										System.out.println("===========ADD Category===========");
										sc.nextLine();
										System.out.println("Enter the category name");
										String catName = sc.nextLine();
										catModel.setCategory_Name(catName);
										boolean rs = catServiceImpli.addCategory(catModel);
										if (rs == true)
											System.out.println("Catcegary Added:");
										else
											System.out.println("Cannot Add Category:");
										break;
									case 2:
										System.out.println("============Update Category============");
										sc.nextLine();
										System.out.println("Enter the Category WE want to change the name :");
										String oldName = sc.nextLine();
										
										System.out.println("Enter the new name for category:");
										String newName=sc.nextLine();

										rs=catServiceImpli.updateCategory(oldName, newName);
										if (rs == true)
											System.out.println("Catcegary Updated:");
										else
											System.out.println("Cannot Update Category:");
										break;
									case 3:
										sc.nextLine();
										System.out.println("============Delete Category============");
										System.out.println("Enter the Category Name WE want to Delete:");
										String delName = sc.nextLine();
										
										rs=catServiceImpli.deleteCategory(delName);
										break;
									case 4:
										System.out.println("=============All CATEGORYS=============");
										catServiceImpli.viewAllCategory();
										break;
									case 5:
										System.out.println("Thank You!");
										System.exit(0);
										break;
										default:
											System.out.println("......INVALID CHOICE.....");
									}
								} while (true);
							case 2:
								do {
									System.out.println("=============Manage Products=============");
									System.out.println("1:Add Product");
									System.out.println("2:Update Product");
									System.out.println("3:delete Product");
									System.out.println("4:Update Stock");
									System.out.println("5:View All Product");
									System.out.println("6:EXIT");
									System.out.println("Enter your choice.....");
									int productChoice=sc.nextInt();
									
									ManageProductServices manageProduct=new ManageProductServicesImpli();
									ProductModel pModel=new ProductModel();
									switch(productChoice)
									{
									case 1:
										sc.nextLine();
										System.out.println("=============ADD Products=============");
										System.out.println("Enter the product name:");
										String pname=sc.nextLine();
										
										System.out.println("Enter the Categary Id :");
										int catId=sc.nextInt();
										
										System.out.println("Enter The Product Price:");
										double pprice=sc.nextDouble();
										
										System.out.println("Enter the Product Stock:");
										int stock=sc.nextInt();
										
										System.out.println("Enter the Decription about the product:");
										sc.nextLine();
										String pDesc=sc.nextLine();
										
										pModel.setProduct_name(pname);
										pModel.setCategory_id(catId);
										pModel.setPrice(pprice);
										pModel.setStock(stock);
										pModel.setDescription(pDesc);
										
										boolean rs=manageProduct.addProduct(pModel);
										if(rs==true)
											System.out.println("Product Added .....");
										else
											System.out.println("Product Not Added....");
										break;
									case 2:
										System.out.println("============Update Product Price===========");
										System.out.println("Enter the product we want to the change the price:");
										int pId=sc.nextInt();
										System.out.println("Enter the new Price");
										double newPrice=sc.nextDouble();
										
										rs=manageProduct.updateProductPrice(pId, newPrice);
										
										if(rs==true)
											System.out.println("Product Price updated .....");
										else
											System.out.println("Product Price Not Updated ....");
											
										break;
									case 3:
										System.out.println("============Delete Product ===========");
										System.out.println("Enter the product name we want to delete:");
										pId=sc.nextInt();
										
										 rs=manageProduct.deleteProduct(pId);

										if(rs==true)
											System.out.println("Product is Deleted .....");
										else
											System.out.println("Product is not Delete....");
											
										break;
									case 4:
										System.out.println("============ Update Stock ===========");
										System.out.println("Enter the product id we want to update Stock:");
										pId=sc.nextInt();
										
										System.out.println("Enter the product new stock");
										int newStock=sc.nextInt();
										
										rs=manageProduct.updateStock(pId, newStock);
										
										if(rs==true)
											System.out.println("Product Stock Updated .....");
										else
											System.out.println("Product stock is not updated....");
										break;
									case 5:
										manageProduct.viewAllProduct();
										break;
									case 6:
										System.out.println("Thank You.....");
										System.exit(0);
										break;
										default:
											System.out.println("......INVALID CHOICE.....");
									}
								}while(true);
							case 3:
								System.out.println("===============Manage Orders================");
								System.out.println("1:View All Orders");
								System.out.println("2:Change Order Status:");
								System.out.println("3:Exit");
								System.out.println("Enter your choice:");
								int mOrderCh=sc.nextInt();
								Manage_OrderServices manageOrder=new Manage_OrderServiceImpli();
								switch(mOrderCh)
								{
								case 1:
									System.out.println("=========View All Orders=========");
									manageOrder.viewAllOrder();
									break;
								case 2:
									
									System.out.println("=========Change Order Status=========");
									System.out.println("Enter the id we will change the status:");
									int o_Id=sc.nextInt();
									System.out.println("1:Shipped");
									System.out.println("2:Delivered");
									System.out.println("Enter the status:");
									int st=sc.nextInt();
									String status=null;
									if(st==1)
										status="Shipped";
									else if(st==2)
										status="Delivered";
									else
									{
										System.out.println("Invalid Status....");
										return;
									}
									
									if(manageOrder.changeOrderStatus(status, o_Id))
										System.out.println("Status Updated");
									else
										System.out.println("Status not update");
									break;
								case 3:
									System.out.println("Thank You");
									System.exit(0);
									break;
									default:
										System.out.println("Invalid Choice");
								}
								break;
							case 4:
								System.out.println("Thank You!");
								System.exit(0);
								break;
							default:
								System.out.println("INVALID CHOICE");
							}
						} while (true);
					}
					else if(userModel.getRole().equals("USER")) {
						do {
							System.out.println("==============" + userModel.getRole() + " Dasbored==============");
							System.out.println("1:Browse Product:");
							System.out.println("2:Add to Cart:");
							System.out.println("3:View Cart:");
							System.out.println("4:Remove the Product from the cart");
							System.out.println("5:Place Order:");
							System.out.println("6:View Order History: ");
							System.out.println("7:Exit");
							
							System.out.println("Enter your choice:");
							int userChoice=sc.nextInt();
							
							AddCartService addCart=new AddCartServiceImpli();
							CartModel cartModel=new CartModel();
							switch(userChoice)
							{
							case 1:
								System.out.println("===========Browse Product===========");
								System.out.println("1:BY Category Name");
								System.out.println("2:BY Product Name");
								System.out.println("3:Exit");
								System.out.println("Enter your choice:");
								int browseChoice=sc.nextInt();
								Browse_ProductService browseProduct=new Browse_ProductServiceImpli();
								switch(browseChoice)
								{
								case 1:
									sc.nextLine();
									System.out.println("Enter the category name:");
									String cName =sc.nextLine();
									browseProduct.BrowerByCategory(cName);
									break;
								case 2:
									sc.nextLine();
									System.out.println("Enter the product name:");
									String pName =sc.nextLine();
									browseProduct.BrowseByProduct(pName);
									break;
								case 3:
									System.exit(0);
									break;
									default:
										System.out.println("Invalid choice....");
								}
								break;
							case 2:
								System.out.println("===========Add to Cart===========");
								System.out.println("Enter the product Id :");
								int p_Id=sc.nextInt();
								System.out.println("Enter the Quantity:");
								int qty=sc.nextInt();
								cartModel.setProduct_id(p_Id);
								cartModel.setUser_id(user_id);
								cartModel.setQuntity(qty);
								
								boolean rs=addCart.addToCart(cartModel);
								if(rs==true)
								{
									System.out.println("Product Added Sussefully...");
								}
								else
								{
									System.out.println("Product not add into the cart...");
								}
								break;
							case 3:
								System.out.println("===========View Cart===========");
								addCart.viewCart(user_id);
								break;
							case 4:
								System.out.println("=========Remove the Product from the cart========");
								System.out.println("Enter the cart Id");
								int cart_Id=sc.nextInt();
								rs=addCart.removeProduct(cart_Id);
								if(rs==true)
									System.out.println("Remove Product from cart....");
								else
									System.out.println("Product Not Found.....");
								break;
							case 5:
								sc.nextLine();
								System.out.println("============Place Order===========");
								System.out.println("Enter the payment type");
								String pType=sc.nextLine();
								
								break;
							case 6:
								break;
							case 7:
								System.out.println("Thank You...");
								System.exit(0);
								break;
								default:
									System.out.println("Inavlid choice");
							}
						}while(true);
					}
				} else {
					System.out.println("Invalid PASSWORD Or MOBILE NUMBER");
				}
				break;
			case 2:
				sc.nextLine();
				System.out.println("Enter the User Name:");
				String userName = sc.nextLine();
				System.out.println("Enter the User Email:");
				String userEmail = sc.nextLine();
				System.out.println("Enter the User Mobile:");
				userMobile = sc.nextLine();
				System.out.println("Enter the User password:");
				userPassword = sc.nextLine();
				String hashPass = BCrypt.hashpw(userPassword, BCrypt.gensalt());

				userModel.setUserName(userName);
				userModel.setUserEmail(userEmail);
				userModel.setUserMobile(userMobile);
				userModel.setPassword(hashPass);
				userModel.setRole(role);
				boolean result = userValidate.RegisterUser(userModel);

				if (result == true) {
					System.out.println(role + " registertion sucessfully");
				} else {
					System.out.println("Some wants to Wrong");
				}
				break;
			case 3:
				System.out.println("Thank You!");
				System.exit(0);
				break;
			default:
				System.out.println("INVALID CHOICE ......");
			}

		} while (true);

	}

}
