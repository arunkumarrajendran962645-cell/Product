package com.Product.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Product.Entity.productEntity;



public interface proRepository extends  JpaRepository<productEntity,Integer> {




}
