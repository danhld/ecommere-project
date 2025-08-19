package com.fullstackdev.ecommerce.dao;

import com.fullstackdev.ecommerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository <Product, Long> {

}
