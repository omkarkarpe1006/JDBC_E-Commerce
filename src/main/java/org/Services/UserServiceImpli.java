package org.Services;

import org.Model.UserModel;
import org.repository.*;

public class UserServiceImpli implements UserRepository{
	UserRepository userRepo= new UserRepoImpli();
	@Override
	public int validateLogin(UserModel userModel) {
		// TODO Auto-generated method stub
		return userRepo.validateLogin(userModel);
	}

	@Override
	public boolean RegisterUser(UserModel userModel) {
		// TODO Auto-generated method stub
		return userRepo.RegisterUser(userModel);
	}
	
}
