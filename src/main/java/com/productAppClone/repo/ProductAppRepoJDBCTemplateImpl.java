package com.productAppClone.repo;

import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository("productRepoJDBCTemp")
@Primary
public class ProductAppRepoJDBCTemplateImpl implements ProductRepo{

	private JdbcTemplate jdbcTemp;
	
	
	public ProductAppRepoJDBCTemplateImpl(JdbcTemplate jdbcTemp) {
		this.jdbcTemp = jdbcTemp;
	}

	@Override
	public List<Product> getAll() {
		return jdbcTemp.query("select * from product", new BeanPropertyRowMapper<>(Product.class));
	}

	@Override
	public Product addProduct(Product pd) {
		// TODO Auto-generated method stub
		return null;
	}

}
