package com.mycompany.discountappmvc.model.product;

import java.util.UUID;

public class Product {
	private String productId;
	private String productName;
	private double basePrice;
	private int amount;
	private String coupon;

	public Product(String productName, double basePrice, int amount, String coupon) {
		this.productId = UUID.randomUUID().toString();
		this.productName = productName;
		this.basePrice = basePrice;
		this.amount = amount;
		this.coupon = coupon;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getBasePrice() {
		return basePrice;
	}

	public void setBasePrice(double basePrice) {
		this.basePrice = basePrice;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public String getCoupon() {
		return coupon;
	}

	public void setCoupon(String coupon) {
		this.coupon = coupon;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", basePrice=" + basePrice + ", amount="
				+ amount + ", coupon=" + coupon + "]";
	}

}
