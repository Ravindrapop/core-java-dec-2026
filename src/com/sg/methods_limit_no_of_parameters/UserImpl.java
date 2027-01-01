package com.sg.methods_limit_no_of_parameters;

public class UserImpl implements User {

	
	@Override
	public UserRegistrationRequest userRegisteration(UserRegistrationRequest request) {
	
		return request;
	}
	
	public static void main(String[] args) 
    {
	User user = new UserImpl();
	UserRegistrationRequest userRegistrationRequest =new UserRegistrationRequest(101,"Shailendra","Gwalior mp");
     
	UserRegistrationRequest userRegisteration = user.userRegisteration(userRegistrationRequest);
	System.out.println(userRegisteration);
    }


}
