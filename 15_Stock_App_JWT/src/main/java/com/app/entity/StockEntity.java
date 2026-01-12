package com.app.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="stock_table")
public class StockEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="stock_id")
	private int stockId;
	
	@Column(name="stock_name",length = 15)
	private String stockName;
	private double price;
	private String market;
	public StockEntity() {
		// TODO Auto-generated constructor stub
	}
	public StockEntity(int stockId, String stockName, double price, String market) {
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
	public String toString() {
		return "StockEntity [stockId=" + stockId + ", stockName=" + stockName + ", price=" + price + ", market="
				+ market + "]";
	}
	
}
