package com.leehk.shoppingMall.order.Repository;

import com.leehk.shoppingMall.order.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderJpaRepository extends JpaRepository<Order, String> {
}
