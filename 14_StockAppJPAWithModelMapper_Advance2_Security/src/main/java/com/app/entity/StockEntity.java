package com.app.entity;

import java.time.LocalDateTime;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "stock_app")
public class StockEntity {
	
	@Id
	@Column(name = "stock_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int stockId;
	private String stockName;
	private double price;
	private String market;
	
	private LocalDateTime createdAt;
	private String createdBy;
	
	public StockEntity() {
		// TODO Auto-generated constructor stub
	}
	
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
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
		StockEntity other = (StockEntity) obj;
		return Objects.equals(market, other.market)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price) && stockId == other.stockId
				&& Objects.equals(stockName, other.stockName);
	}
	
	@Override
	public String toString() {
		return "StockEntity [stockId=" + stockId + ", stockName=" + stockName + ", price=" + price + ", market="
				+ market + "]";
	}
	
	
	
	
	
	

}
