package br.edu.catolica.ppi.ms_product.repository;

import br.edu.catolica.ppi.ms_product.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findByDescriptionAndMaker(String description, String maker);
}

