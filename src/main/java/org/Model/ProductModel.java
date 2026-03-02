package org.Model;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {
	private int product_id;
	private String product_name;
	private int category_id;
	private double price;
	private int stock;
	private String description;
	private Date created_At;
}
