package com.app.dto;

import java.util.Objects;

public class StockDto {
	private String stockId;
	private String stockName;
	private double price;
	private String market;
	public StockDto() {
		// TODO Auto-generated constructor stub
	}
	public StockDto(String stockId, String stockName, double price, String market) {
		super();
		this.stockId = stockId;
		this.stockName = stockName;
		this.price = price;
		this.market = market;
	}
	public String getStockId() {
		return stockId;
	}
	public void setStockId(String stockId) {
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
