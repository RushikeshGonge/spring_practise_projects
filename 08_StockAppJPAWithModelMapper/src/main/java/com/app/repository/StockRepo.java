package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.app.entity.StockEntity;



@Repository
public interface StockRepo extends JpaRepository<StockEntity, Integer>{
	

}
