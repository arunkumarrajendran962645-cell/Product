package com.GST.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.GST.Dao.GstDao;
import com.GST.Entity.GstEntity;

@RestController
public class GstController {
	@Autowired
	GstDao ab;
	@PostMapping(value="postAll")
	public String postAll(@RequestBody List<GstEntity> g) {
		return ab.postAll(g);
	}
	
	@GetMapping(value="getAll")
	public List<GstEntity>getAll() {
		return ab.getAll();
	}
	@GetMapping(value="getbytax/{a}")
	public Integer getbytax(@PathVariable int a) {
		return ab.getbytax(a);
	}

}
