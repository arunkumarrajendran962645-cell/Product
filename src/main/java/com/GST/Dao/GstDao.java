package com.GST.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.GST.Entity.GstEntity;
import com.GST.Repository.GstRepository;


@Repository
public class GstDao {
	@Autowired
	GstRepository ac;
	public String postAll(List<GstEntity> g) {
		ac.saveAll(g);
		return "save successfully" ;
	}
	public List<GstEntity> getAll() {
	    return	ac.findAll();
		
	}
	public Integer getbytax(int a) {
		return ac.getbytax(a);
	}

}
