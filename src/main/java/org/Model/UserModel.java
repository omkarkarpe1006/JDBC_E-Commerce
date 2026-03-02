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
public class UserModel {
	private int userId;
	private String userName;
	private String userEmail;
	private String userMobile;
	private String password;
	private String role;
	private Date date;
}
