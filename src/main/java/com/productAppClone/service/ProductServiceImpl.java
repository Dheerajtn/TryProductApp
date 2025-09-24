package com.productAppClone.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.productAppClone.repo.Product;
import com.productAppClone.repo.ProductRepo;
import com.productAppClone.repo.ProductRepoImpl;

@Service
public class ProductServiceImpl implements ProductService {
	private ProductRepo pdr;
	
	public ProductServiceImpl(ProductRepo pdr) {
		this.pdr = pdr;
	}


	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		return pdr.getAll();
	}


	@Override
	public void addProduct(Product product) {
		// TODO Auto-generated method stub
		
	}
	
}
