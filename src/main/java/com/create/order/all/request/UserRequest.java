package com.create.order.all.request;

import java.util.List;

public class UserRequest {

	private String userName;
	private String password;
	private String status;
	private List<UserPhoneRequest> phones;
	private List<UserEmailRequest> emails;
	private List<OrderRequest> orders;

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<UserPhoneRequest> getPhones() {
		return phones;
	}

	public void setPhones(List<UserPhoneRequest> phones) {
		this.phones = phones;
	}

	public List<UserEmailRequest> getEmails() {
		return emails;
	}

	public void setEmails(List<UserEmailRequest> emails) {
		this.emails = emails;
	}

	public List<OrderRequest> getOrders() {
		return orders;
	}

	public void setOrders(List<OrderRequest> orders) {
		this.orders = orders;
	}
}
