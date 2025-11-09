package tn.aymen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.aymen.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
