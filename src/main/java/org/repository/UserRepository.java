package org.repository;

import org.Model.UserModel;

public interface UserRepository {
	public int validateLogin(UserModel userModel);
	public boolean RegisterUser(UserModel userModel);
}
