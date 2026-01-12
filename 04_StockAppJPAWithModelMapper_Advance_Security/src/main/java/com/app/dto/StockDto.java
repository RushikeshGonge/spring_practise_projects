package com.app.dto;

import java.time.LocalDateTime;

public class StockDto {
	private int stockId;
	private String stockName;
	private double price;
	private String market;
	
	private LocalDateTime availableFrom;
	private String owner;
	
	public StockDto() {
		// TODO Auto-generated constructor stub
	}
	
	public StockDto(String stockName, double price, String market, LocalDateTime availableFrom, String owner) {
		super();
		this.stockName = stockName;
		this.price = price;
		this.market = market;
		this.availableFrom = availableFrom;
		this.owner = owner;
	}
	public LocalDateTime getAvailableFrom() {
		return availableFrom;
	}
	public void setAvailableFrom(LocalDateTime availableFrom) {
		this.availableFrom = availableFrom;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}
	public int getStockId() {
		return stockId;
	}
	
	public void setStockId(int stockId) {
		this.stockId = stockId;
	}

	public String getStockName() {
		return stockName;
	}

	public void setStockName(String stockName) {
		this.stockName = stockName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public String getMarket() {
		return market;
	}

	public void setMarket(String market) {
		this.market = market;
	}

	@Override
	public String toString() {
		return "StockDto [stockId=" + stockId + ", stockName=" + stockName + ", price=" + price + ", market=" + market
				+ "]";
	}
	
	

}
