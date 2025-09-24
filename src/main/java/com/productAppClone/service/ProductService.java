package com.productAppClone.service;

import java.util.List;

import com.productAppClone.repo.Product;

public interface ProductService {
	public List<Product> getAll();
	public void addProduct(Product product);
}
