package com.tatianaconde.webfluxsql.service;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import com.tatianaconde.webfluxsql.model.Product;

public interface ProductService {

    Flux<Product> listar();

    Mono<Product> crear(Product product);

    Mono<Product> editar(Long id, Product product);

    Mono<Product> eliminarLogico(Long id);

    Mono<Void> eliminarFisico(Long id);
}