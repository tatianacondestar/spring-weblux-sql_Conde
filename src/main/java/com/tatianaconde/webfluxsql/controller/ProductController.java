package com.tatianaconde.webfluxsql.controller;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import com.tatianaconde.webfluxsql.model.Product;
import com.tatianaconde.webfluxsql.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/productos")

@Tag(
    name = "Productos",
    description = "API para gestionar productos: crear, listar, editar y eliminar productos"
)

public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service){
        this.service = service;
    }

    @Operation(
        summary = "Listar productos",
        description = "Obtiene la lista de todos los productos registrados en la base de datos"
    )
    @GetMapping
    public Flux<Product> listar(){
        return service.listar();
    }

    @Operation(
        summary = "Crear producto",
        description = "Permite registrar un nuevo producto en la base de datos"
    )
    @PostMapping
    public Mono<Product> crear(@RequestBody Product product){
        return service.crear(product);
    }

    @Operation(
        summary = "Editar producto",
        description = "Permite actualizar la información de un producto existente mediante su ID"
    )
    @PutMapping("/{id}")
    public Mono<Product> editar(@PathVariable Long id,@RequestBody Product product){
        return service.editar(id,product);
    }

    @Operation(
        summary = "Eliminar producto lógico",
        description = "Desactiva el producto cambiando su estado activo a false sin eliminarlo de la base de datos"
    )
    @PutMapping("/eliminar-logico/{id}")
    public Mono<Product> eliminarLogico(@PathVariable Long id){
        return service.eliminarLogico(id);
    }

    @Operation(
        summary = "Eliminar producto físico",
        description = "Elimina completamente un producto de la base de datos"
    )
    @DeleteMapping("/{id}")
    public Mono<Void> eliminarFisico(@PathVariable Long id){
        return service.eliminarFisico(id);
    }
}