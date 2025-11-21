package com.Product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.productEntity;
import com.Product.Service.proService;


@RestController
public class proController {
	@Autowired
	proService ab ;
	@PostMapping(value="PostAll")
	public String postAll(@RequestBody List<productEntity> p) {
	return ab.postAll(p);
	}

	@GetMapping(value="getAll")
	public List<productEntity> getAll() {
	return ab.getAll();
	}
}
