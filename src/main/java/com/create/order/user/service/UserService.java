package com.create.order.user.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.create.order.all.request.OrderRequest;
import com.create.order.all.request.UserEmailRequest;
import com.create.order.all.request.UserPhoneRequest;
import com.create.order.all.request.UserRequest;
import com.create.order.order.entity.OrderEntity;
import com.create.order.order.repository.OrderRepo;
import com.create.order.user.email.entity.UserEmailEntity;
import com.create.order.user.entity.UserEntity;
import com.create.order.user.phone.entity.UserPhoneEntity;
import com.create.order.user.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;
	@Autowired
	OrderRepo orderRepo;
	public String createUser(UserRequest request) {
		UserEntity userEntity = new UserEntity();
		
		userEntity.setUserName(request.getUserName());
		userEntity.setPassword(request.getPassword());
		userEntity.setStatus(request.getStatus());
		
		List<UserEmailEntity> emailList = new ArrayList<UserEmailEntity>();
		for (UserEmailRequest userEmail : request.getEmails()) {
			UserEmailEntity emailEntity = new UserEmailEntity();
			emailEntity.setEmail(userEmail.getEmail());
			emailEntity.setType(userEmail.getType());
			emailEntity.setUser(userEntity);
			emailList.add(emailEntity);
		}
		userEntity.setEmails(emailList);
		
		List<UserPhoneEntity> phoneList = new ArrayList<UserPhoneEntity>();
		for (UserPhoneRequest userPhone: request.getPhones()) {
			UserPhoneEntity phoneEntity = new UserPhoneEntity();
			phoneEntity.setPhoneNumber(userPhone.getPhoneNumber());
			phoneEntity.setType(userPhone.getType());
			phoneEntity.setUser(userEntity);
			phoneList.add(phoneEntity);
		}
		userEntity.setPhones(phoneList);
		
		
		List<OrderEntity>orderList = new ArrayList<OrderEntity>();
		for (OrderRequest list1 : request.getOrders()) {
			OrderEntity orderEntity = new OrderEntity();
			orderEntity.setOrderDate(list1.getOrderDate());
			orderEntity.setOrderNumber(list1.getOrderNumber());
			orderEntity.setStatus(list1.getStatus());
			orderEntity.setTotalAmount(list1.getTotalAmount());
			orderEntity.setUser(userEntity);
			orderList.add(orderEntity);
		}
		userEntity.setOrders(orderList);
		UserEntity userEntity1 = userRepository.save(userEntity);
		if (userEntity1 != null) {
			return "succesful";
		}
		return null;
	}
	public String findUser(String name) {
		UserEntity userEntity1 = userRepository.findUsersByUserNameContaining(name);
		if (userEntity1 != null) {
			return "succesful";
		}
		return null;
	}
	public String orderByUserName(String name) {
		List<OrderEntity>entity = orderRepo.findByUserNameContaining(name);
		for (OrderEntity orderEntity : entity) {
			System.out.println(orderEntity.getOrderNumber());
		}
		int re = entity.size();
		if (re > 0) {
			return "the total number of order for this user : "+name+" is "+re;
		}
		return null;
	}
}
