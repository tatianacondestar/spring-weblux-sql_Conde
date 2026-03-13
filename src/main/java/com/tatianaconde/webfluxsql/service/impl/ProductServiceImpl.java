package com.tatianaconde.webfluxsql.service.impl;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import com.tatianaconde.webfluxsql.model.Product;
import com.tatianaconde.webfluxsql.repository.ProductRepository;
import com.tatianaconde.webfluxsql.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository){
        this.repository = repository;
    }

    @Override
    public Flux<Product> listar(){
        return repository.findAll();
    }

    @Override
    public Mono<Product> crear(Product product){
        return repository.save(product);
    }

    @Override
    public Mono<Product> editar(Long id, Product product){
        return repository.findById(id)
                .flatMap(p -> {
                    p.setName(product.getName());
                    p.setDescription(product.getDescription());
                    p.setPrice(product.getPrice());
                    p.setStock(product.getStock());
                    p.setCategory(product.getCategory());
                    p.setBrand(product.getBrand());
                    return repository.save(p);
                });
    }

    @Override
    public Mono<Product> eliminarLogico(Long id){
        return repository.findById(id)
                .flatMap(p -> {
                    p.setActivo(false);
                    return repository.save(p);
                });
    }

    @Override
    public Mono<Void> eliminarFisico(Long id){
        return repository.deleteById(id);
    }
}