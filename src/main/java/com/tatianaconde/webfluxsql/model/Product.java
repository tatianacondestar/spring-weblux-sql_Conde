package com.tatianaconde.webfluxsql.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("product")
public class Product {

    @Id
    private Long id;

    private String name;
    private String description;
    private Double price;
    private Integer stock;
    private String category;
    private String brand;
    private Boolean activo;

    @Column("created_at")
    private LocalDateTime createdAt;

    public Product(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }

    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description = description; }

    public Double getPrice(){ return price; }
    public void setPrice(Double price){ this.price = price; }

    public Integer getStock(){ return stock; }
    public void setStock(Integer stock){ this.stock = stock; }

    public String getCategory(){ return category; }
    public void setCategory(String category){ this.category = category; }

    public String getBrand(){ return brand; }
    public void setBrand(String brand){ this.brand = brand; }

    public Boolean getActivo(){ return activo; }
    public void setActivo(Boolean activo){ this.activo = activo; }

    public LocalDateTime getCreatedAt(){ return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt){ this.createdAt = createdAt; }
}