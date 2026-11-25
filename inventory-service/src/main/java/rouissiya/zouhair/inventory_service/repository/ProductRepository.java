package rouissiya.zouhair.inventory_service.repository;

import rouissiya.zouhair.inventory_service.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}