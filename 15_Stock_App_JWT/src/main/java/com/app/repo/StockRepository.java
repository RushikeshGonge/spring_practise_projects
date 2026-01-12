package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.StockEntity;

public interface StockRepository extends JpaRepository<StockEntity, Integer>{
	
}
