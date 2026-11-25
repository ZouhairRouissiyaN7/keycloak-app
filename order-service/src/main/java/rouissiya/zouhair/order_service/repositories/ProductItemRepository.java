package rouissiya.zouhair.order_service.repositories;

import rouissiya.zouhair.order_service.entities.ProductItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductItemRepository extends JpaRepository<ProductItem, Long> {
}
