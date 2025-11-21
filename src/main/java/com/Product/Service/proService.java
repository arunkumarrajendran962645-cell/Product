package com.Product.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Product.Dao.proDao;
import com.Product.Entity.productEntity;

@Service
public class proService {
		@Autowired
		proDao ac;
		public String postAll(List<productEntity> p) {
		return ac.postAll(p);
		}
		
		public List<productEntity> getAll() {
		return ac.getAll();
		}

	}


