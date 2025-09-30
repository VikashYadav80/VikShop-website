package com.example.website.repository;

import com.example.website.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface

OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUserEmail(String userEmail);

}