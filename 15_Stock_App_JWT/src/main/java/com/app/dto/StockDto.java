package com.app.dto;

import java.util.Objects;

public class StockDto {
	private int stockId;
	private String stockName;
	private double price;
	private String market;
	public StockDto() {
		// TODO Auto-generated constructor stub
	}
	public StockDto(int stockId, String stockName, double price, String market) {
		super();
		this.stockId = stockId;
		this.stockName = stockName;
		this.price = price;
		this.market = market;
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
	public int hashCode() {
		return Objects.hash(market, price, stockId, stockName);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		StockDto other = (StockDto) obj;
		return Objects.equals(market, other.market)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price) && stockId == other.stockId
				&& Objects.equals(stockName, other.stockName);
	}
	@Override
	public String toString() {
		return "StockDto [stockId=" + stockId + ", stockName=" + stockName + ", price=" + price + ", market=" + market
				+ "]";
	}
	
	
	
	
	
}
