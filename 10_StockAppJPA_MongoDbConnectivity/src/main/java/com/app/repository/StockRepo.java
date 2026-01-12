package com.app.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.app.document.StockDocument;

@Repository
public interface StockRepo extends MongoRepository<StockDocument, String>{
	
	

}
