package com.productAppClone.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.productAppClone.repo.Product;
import com.productAppClone.service.ProductService;

@RestController
@RequestMapping("api")
public class ProductController {
	private ProductService pds;

	public ProductController(ProductService pds) {
		this.pds = pds;
	}
	@GetMapping("products")
	public List<Product> getAll(){
		return pds.getAll();
	}
	
}
