package org.repository;

import java.sql.Connection;

import org.DBIntialize.DBIntialize;
import org.Model.UserModel;
import org.mindrot.jbcrypt.BCrypt;


public class UserRepoImpli extends DBIntialize implements UserRepository {

	@Override
	public int validateLogin(UserModel userModel) {
		String userMobile=userModel.getUserMobile();
		String userPassword=userModel.getPassword();
		String role=userModel.getRole();
		int user_id=0;
		try {
			
			stmt=conn.prepareStatement("select * from users where mobile=? and role=?" );
			stmt.setString(1,userMobile);
			stmt.setString(2, role);
			rs=stmt.executeQuery();
			 if (rs.next()) {
				 String storedPassword = rs.getString("password");

				    if (BCrypt.checkpw(userPassword, storedPassword)){
				        user_id=rs.getInt("user_id");
				    }
			 }
		}catch(Exception ex)
		{
			System.out.println("Error is "+ex);
			
		}
		return user_id;
	}

	@Override
	public boolean RegisterUser(UserModel userModel) {
		boolean flag=false;
		try {
			String sql="insert into users(name,email,mobile,password,role) values(?,?,?,?,?)";
			stmt=conn.prepareStatement(sql);
			stmt.setString(1,userModel.getUserName());
			stmt.setString(2, userModel.getUserEmail());
			stmt.setString(3, userModel.getUserMobile());
			stmt.setString(4,userModel.getPassword());
			stmt.setString(5, userModel.getRole());
		int rs=stmt.executeUpdate();
		if(rs>0)
			flag=true;
		}catch(Exception ex)
		{
			System.out.println("ERROR is ===>"+ex);
		}
		return flag;
	}
	
}
