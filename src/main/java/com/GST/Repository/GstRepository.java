package com.GST.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.GST.Entity.GstEntity;

public interface GstRepository extends JpaRepository<GstEntity, Integer>{
	
	@Query(value="select taxpercentage from  gst.gst_details where hsncode=?1",nativeQuery = true)

	Integer getbytax(int a);
	
}
