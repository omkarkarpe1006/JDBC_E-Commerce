package org.Services;

import org.Model.UserModel;

public interface UserService {
	public int validateLogin(UserModel userModel);
	public boolean RegisterUser(UserModel userModel);
}
