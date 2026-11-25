package rouissiya.zouhair.order_service.repositories;

import rouissiya.zouhair.order_service.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}