package com.store.beststore.services;

import org.springframework.data.jpa.repository.JpaRepository;

import com.store.beststore.model.Product;

public interface ProductsRepository extends JpaRepository<Product,Integer> {

}
