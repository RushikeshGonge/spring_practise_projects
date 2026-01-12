package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.app.entity.StockEntity;



@Repository
public interface StockRepo extends JpaRepository<StockEntity, Integer>{
	
	public StockEntity findByStockName(String stockName);
	public List<StockEntity> findByMarket(String market);
	
	public List<StockEntity> findByStockNameAndMarket(String stockName,String market);
	
	public List<StockEntity> findByStockNameLike(String stockName);
	
	public List<StockEntity> findByOrderByPriceAsc();
	public List<StockEntity> findByOrderByPriceDesc();
	
	// JPQL(Java Persistence Query Language)
		@Query(value="SELECT se from StockEntity se WHERE se.stockName LIKE %:name%")
		public StockEntity searchStock(String name);
		// SQL
		@Query(value ="select * from stock_app where market=?1",nativeQuery = true )
		public List<StockEntity> searchStocksByMarket(String marketName);
		
}

