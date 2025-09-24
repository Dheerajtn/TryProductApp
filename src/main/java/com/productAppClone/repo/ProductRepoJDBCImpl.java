package com.productAppClone.repo;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Repository;
@Repository("productRepoJdbc")

public class ProductRepoJDBCImpl implements ProductRepo{

	private DataSource ds;
	
	
	public ProductRepoJDBCImpl(DataSource ds) {
		this.ds = ds;
	}

	@Override
	public List<Product> getAll() {
		List<Product> list = new ArrayList<>();
		try {
			Connection con = ds.getConnection();
			Statement st = con.createStatement();
			ResultSet res = st.executeQuery("select * from product");
			while(res.next()) {
				list.add(new Product(res.getInt(1),res.getString(2),res.getBigDecimal(3)));
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Product addProduct(Product pd) {
		// TODO Auto-generated method stub
		return null;
	}

}
