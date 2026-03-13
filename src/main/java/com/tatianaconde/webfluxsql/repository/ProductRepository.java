package com.tatianaconde.webfluxsql.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import com.tatianaconde.webfluxsql.model.Product;

public interface ProductRepository extends ReactiveCrudRepository<Product, Long> {

}