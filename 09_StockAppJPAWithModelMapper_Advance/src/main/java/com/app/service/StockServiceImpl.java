package com.app.service;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import com.app.dto.StockDto;
import com.app.entity.StockEntity;
import com.app.exception.InvalidStockIdException;
import com.app.repository.StockRepo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Service
public class StockServiceImpl implements StockService {
	
	@Autowired
	private StockRepo repo;	
	
	@Autowired
	private ModelMapper modelMapper;
	
	@Override
	public StockDto addNew(StockDto stock) {
		StockEntity e = convertDtoToEntity(stock);
		repo.save(e);
		return convertEntityToDto(e);
		
	}
	@Override
		public void addAllStocks(List<StockEntity> stockList) {
			// TODO Auto-generated method stub
		
			repo.saveAll(stockList);
			
		}	
	@Override
	public boolean deleteStockById(int id) {
		if(repo.existsById(id)) {
			repo.deleteById(id);
			return true;
		}
		return false;
			
		}
	@Override
	public boolean deleteAllStocks() {
		// TODO Auto-generated method stub
		repo.deleteAll();
		return true;
	}
	@Override
	public List<StockDto> getAllStock() {
		List<StockEntity> entityList=repo.findAll();
		
		List<StockDto> dtoList = new ArrayList<>();
		
		for(StockEntity e : entityList)
		{
			StockDto dto = convertEntityToDto(e);
			dtoList.add(dto);
		}
		return dtoList;
		
	}
	@Override
	public StockDto getStockById(int id) {
		Optional<StockEntity> op=repo.findById(id);
		StockEntity e = new StockEntity();
		e = op.get();
		if(op.isPresent()) {
			StockDto dto = convertEntityToDto(e);
			
			return dto;
			
		}
		return null;
		
	}
//	@Override
//	public void load() {
//		// TODO Auto-generated method stub
//		List<StockDto> data;
//		data = new ArrayList<>();
//		data.add(new StockDto("SBI",500,"BSE"));
//		data.add(new StockDto("MRF",150000,"NSE"));
//		data.add(new StockDto("ICICI",5050,"BSE"));
//		data.add(new StockDto("ZENSAR",800,"NSE"));
//		data.add(new StockDto("RELIANCE",2500,"BSE"));
//		data.add(new StockDto("INFOSYS",3500,"BSE"));
//		data.add(new StockDto("TCS",5400,"NSE"));
//		data.add(new StockDto("BHEL",5600,"BSE"));
//		data.add(new StockDto("BP",2200,"NSE"));
//		
//		List<StockEntity> entityList = new ArrayList<>();
//		for(StockDto s : data)
//		{
//			StockEntity e = convertDtoToEntity(s);			
//			entityList.add(e);
//		}
//		
//		repo.saveAll(entityList);
//		
//	}
	@Override
	public StockDto updateStock(StockDto stock) {
		// TODO Auto-generated method stub
		StockDto dto = getStockById(stock.getStockId());
		if(dto!= null)
		{
			StockEntity entity = convertDtoToEntity(stock);
			entity = repo.save(entity);
			return convertEntityToDto(entity);
		}
		return null;
	}
	
	private StockEntity convertDtoToEntity(StockDto dto) {
		// 1. step : create type map object
		TypeMap<StockDto, StockEntity> typeMap=modelMapper.typeMap(StockDto.class, StockEntity.class);
		
		typeMap.addMappings((mapper)->{
			
			mapper.map(source->source.getOwner(), StockEntity::setCreatedBy);
			mapper.map(source->source.getAvailableFrom(), StockEntity::setCreatedAt);
			
		});
		
		
		return modelMapper.map(dto, StockEntity.class);
		
	}
	
	private StockDto convertEntityToDto(StockEntity entity) {
		TypeMap<StockEntity, StockDto> typeMap=modelMapper.typeMap(StockEntity.class,StockDto.class);
		
		typeMap.addMappings((mapper)->{
			mapper.map(source->source.getCreatedBy(), StockDto::setOwner);
			mapper.map(source->source.getCreatedAt(), StockDto::setAvailableFrom);
		});
		return modelMapper.map(entity, StockDto.class);
	}
	
	@Override
	public StockDto findByName(String stockName) {
		StockEntity entity=repo.findByStockName(stockName);
		return convertEntityToDto(entity);
	}

	@Override
	public List<StockDto> findByMarket(String market) {
		List<StockEntity> list=repo.findByMarket(market);
		List<StockDto> dtoList=new ArrayList<>();
		for(StockEntity se:list) {
			StockDto dto=convertEntityToDto(se);
			dtoList.add(dto);
		}
		return dtoList;
	}

	@Override
	public List<StockDto> findByNameAndMarket(String name, String market) {
		// TODO Auto-generated method stub
		List<StockEntity> entityList=repo.findByStockNameAndMarket(name, market);
		
		List<StockDto> dtoList = new ArrayList<>();
		
		for(StockEntity e : entityList)
		{
			StockDto dto = new StockDto();
			dto = convertEntityToDto(e);
			dtoList.add(dto);
		}
		return dtoList;
	}

	@Override
	public List<StockDto> findByNameLike(String name) {
		// TODO Auto-generated method stub
		List<StockEntity> entityList=repo.findByStockNameLike(name);
		
		List<StockDto> dtoList = new ArrayList<>();
		
		for(StockEntity e : entityList)
		{
			StockDto dto = new StockDto();
			dto = convertEntityToDto(e);
			dtoList.add(dto);
		}
		
		return dtoList;
	}

	@Override
	public List<StockDto> findByOrderByPrice(String sortType) {
		if(sortType.equalsIgnoreCase("ASC")) {
			List<StockEntity> list=repo.findByOrderByPriceAsc();
			List<StockDto> dtoList=new ArrayList<>();
			for(StockEntity se:list) {
				StockDto dto=convertEntityToDto(se);
				dtoList.add(dto);
			}
			return dtoList;
		}
		else if(sortType.equalsIgnoreCase("DESC")) {
			List<StockEntity> list=repo.findByOrderByPriceDesc();
			List<StockDto> dtoList=new ArrayList<>();
			for(StockEntity se:list) {
				StockDto dto=convertEntityToDto(se);
				dtoList.add(dto);
			}
			return dtoList;
		}
		else
			throw new RuntimeException("Invalid sort type : "+sortType);
	}
	
	@Override
	public StockDto searchStock(String name) {
		// TODO Auto-generated method stub
		StockEntity e=repo.searchStock(name);
		if(e!= null) return convertEntityToDto(e);
		return null;
	}
	
	@Override
	public List<StockDto> searchStockByMarket(String market) {
		// TODO Auto-generated method stub
		List<StockEntity> eList=repo.searchStocksByMarket(market);
		List<StockDto> dtoList = new ArrayList<>();
		
		for(StockEntity e : eList)
		{
			StockDto dto = convertEntityToDto(e);
			dtoList.add(dto);
		}
		return dtoList;
	}
	
	@Override
		public Page<StockEntity> findByPage(int index, int recordsPerPage) {
			// TODO Auto-generated method stub
		Pageable pageable=PageRequest.of(index, recordsPerPage);
		Page<StockEntity> page=repo.findAll(pageable);
		return page;		
		}
	
	@Autowired
	EntityManager entityManager;
	
	@Override
	public List<StockDto> searchStockByMultipleCondition(String searchText, String market, String stockName,
			String sortType, int index, int recordsPerPage) {
		// TODO Auto-generated method stub
		CriteriaBuilder criteriaBuilder=entityManager.getCriteriaBuilder();
		CriteriaQuery<StockEntity> criteriaQuery=criteriaBuilder.createQuery(StockEntity.class);
		Root<StockEntity> root=criteriaQuery.from(StockEntity.class);
		
		//create empty predicates
		Predicate searchTextPredicate=criteriaBuilder.and();
		Predicate namePredicate=criteriaBuilder.and();
		Predicate marketPredicate=criteriaBuilder.and();
		
		
		if(searchText!=null && !"".equals(searchText))
		{
			Predicate nameSearchTextPredicate = criteriaBuilder.like(root.get("stockName"), "%"+searchText+"%");
			Predicate marketSearchTextPredicate = criteriaBuilder.like(root.get("market"), "%"+searchText+"%");
			searchTextPredicate=criteriaBuilder.or(nameSearchTextPredicate,marketSearchTextPredicate);
			criteriaQuery.where(searchTextPredicate);
		}
		
		if(stockName!=null && !"".equals(stockName))
		{
			namePredicate=criteriaBuilder.equal(root.get("stockName"), stockName);
			criteriaQuery.where(namePredicate);
		}
		
		if(market!=null && !"".equals(market))
		{
			marketPredicate=criteriaBuilder.equal(root.get("market"), market);
			criteriaQuery.where(marketPredicate);
		}
		
		if(sortType!=null && !"".equals(sortType))
		{
			if(sortType.equalsIgnoreCase("asc"))
			{
				criteriaQuery.orderBy(criteriaBuilder.asc(root.get("price")));
			}
			else if(sortType.equalsIgnoreCase("desc"))
			{
				criteriaQuery.orderBy(criteriaBuilder.desc(root.get("price")));
			}
		}
		
		Predicate finalPredicate=criteriaBuilder.and(searchTextPredicate,namePredicate,marketPredicate);
		criteriaQuery.where(finalPredicate);
		
		TypedQuery<StockEntity> typedQuery=entityManager.createQuery(criteriaQuery);
		
		typedQuery.setFirstResult(index);
		typedQuery.setMaxResults(recordsPerPage);
		
		List<StockEntity> list = typedQuery.getResultList();
		List<StockDto> dtolist = new ArrayList<>();
		
		for(StockEntity se:list)
		{
			StockDto dto = convertEntityToDto(se);
			dtolist.add(dto);
		}
		
		
		
		
		return dtolist;
	}
	

}
