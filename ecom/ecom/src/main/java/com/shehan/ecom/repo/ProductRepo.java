package com.shehan.ecom.repo;

import com.shehan.ecom.model.product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<product,Integer> {
}
