package com.productAppClone.repo;

import java.util.List;

public interface ProductRepo {
	public List<Product> getAll();
	public Product addProduct(Product pd);
}
