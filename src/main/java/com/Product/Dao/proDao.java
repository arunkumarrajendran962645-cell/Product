package com.Product.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Product.Entity.productEntity;
import com.Product.Repository.proRepository;

@Repository
public class proDao {
	@Autowired
	proRepository ad;
	public String postAll(List<productEntity> p) {
	ad.saveAll(p);
	return "Save Successfully";
	}
	
	public List<productEntity> getAll() {
	return ad.findAll();
	
	}
}
