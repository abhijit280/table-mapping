package com.create.order.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.create.order.order.entity.OrderEntity;

@Repository
public interface OrderRepo extends CrudRepository<OrderEntity, Integer>{

	@Query(value = "SELECT * FROM orders WHERE user_id IN (SELECT id FROM users WHERE user_name LIKE CONCAT('%', ?1, '%'))", nativeQuery = true)
	public List<OrderEntity> findByUserNameContaining(String name);
}
