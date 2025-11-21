package com.GST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GST.Dao.GstDao;
import com.GST.Entity.GstEntity;

@Service
public class GstService {
	@Autowired
	GstDao ad;
	public String postAll(List<GstEntity>  g) {
		return ad.postAll(g);
	}
	public List<GstEntity>getAll() {
		return ad.getAll();
	}
	public Integer getbytax(int a) {
		return ad.getbytax(a);
	}

}
