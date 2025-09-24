package com.productAppClone.repo;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;

@Repository("productRepoJPA")

public class ProductAppRepoJPAImpl implements ProductRepo{

	private EntityManager em;
	
	
	public ProductAppRepoJPAImpl(EntityManager em) {
		this.em = em;
	}

	@Override
	public List<Product> getAll() {
		// TODO Auto-generated method stub
		return em.createQuery("select p from Product p",Product.class).getResultList();
	}

	@Override
	public Product addProduct(Product pd) {
		// TODO Auto-generated method stub
		return null;
	}

}
