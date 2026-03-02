package org.Model;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class OrderModel {
	private int order_Id;
	private  int user_Id;
	private double total_Ammount;
	private String Payment_Type;
	private String emi_Option;
	private String status;
	private Date order_date;
}
