package com.applexzs.cartapp.repositories;

import com.applexzs.cartapp.models.entities.Product;
import org.springframework.data.repository.CrudRepository;


public interface IProductRepository extends CrudRepository<Product, Long> {
}
