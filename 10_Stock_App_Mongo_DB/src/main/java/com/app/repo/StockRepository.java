package com.app.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.app.document.StockDocument;

public interface StockRepository extends MongoRepository<StockDocument	, String>{
	
}
