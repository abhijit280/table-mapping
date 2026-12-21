package com.create.order.user.entity;

import java.util.List;

import com.create.order.order.entity.OrderEntity;
import com.create.order.user.email.entity.UserEmailEntity;
import com.create.order.user.phone.entity.UserPhoneEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@Column(nullable = false)
	private String userName;

	@Column(nullable = false)
	private String password;

	private String status;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<UserPhoneEntity> phones;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<UserEmailEntity> emails;

	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	private List<OrderEntity> orders;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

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

	public List<UserPhoneEntity> getPhones() {
		return phones;
	}

	public void setPhones(List<UserPhoneEntity> phones) {
		this.phones = phones;
	}

	public List<UserEmailEntity> getEmails() {
		return emails;
	}

	public void setEmails(List<UserEmailEntity> emails) {
		this.emails = emails;
	}

	public List<OrderEntity> getOrders() {
		return orders;
	}

	public void setOrders(List<OrderEntity> orders) {
		this.orders = orders;
	}
}

