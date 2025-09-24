package com.productAppClone.repo;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class ProductRepoImpl implements ProductRepo {

	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		System.out.println("list of products using listt");
		return List.of(new Product (1,"laptop",BigDecimal.valueOf(1200.2)), new Product(2,"mobile",BigDecimal.valueOf(555.7)));
	}

	@Override
	public Product addProduct(Product pd) {
		// TODO Auto-generated method stub
		return null;
	}
	
}
