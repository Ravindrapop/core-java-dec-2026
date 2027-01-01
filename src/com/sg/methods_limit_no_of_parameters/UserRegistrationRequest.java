package com.sg.methods_limit_no_of_parameters;

public class UserRegistrationRequest {
	private int userId;
	private String userName;
	private String userAddress;

	public UserRegistrationRequest() {
	}

	public UserRegistrationRequest(int userId, String userName, String userAddress) {
		super();
		this.userId = userId;
		this.userName = userName;
		this.userAddress = userAddress;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserAddress() {
		return userAddress;
	}

	public void setUserAddress(String userAddress) {
		this.userAddress = userAddress;
	}

	@Override
	public String toString() {
		return "UserRegistrationRequest [userId=" + userId + ", userName=" + userName + ", userAddress=" + userAddress
				+ "]";
	}

}
