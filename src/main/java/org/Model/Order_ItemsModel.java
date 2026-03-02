package org.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Order_ItemsModel {
	private int order_Items_Id;
	private int Order_Id;
	private int product_id;
	private int quantity;
	private double price;
}
