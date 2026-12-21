package com.create.order.user.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.create.order.order.entity.OrderEntity;
import com.create.order.user.entity.UserEntity;

@Repository
public interface UserRepository extends CrudRepository<UserEntity, Integer>{

//	public UserEntity findUsersByUserName(String name);
	public UserEntity findUsersByUserNameContaining(String name);
	
}
