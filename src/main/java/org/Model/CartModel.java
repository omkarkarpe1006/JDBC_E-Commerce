package org.Model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor

public class CartModel {
	private int cart_id ;
	private int user_id;
	private int product_id;
	private int quntity;
}
