package br.com.angeloni.spring_actuator.repository;

import java.math.BigInteger;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.angeloni.spring_actuator.domain.entity.Order;

public interface OrderRepository extends JpaRepository<Order, BigInteger> {

}
