package com.order.entity;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="Order_TB")

public class Order {
	@Id
	@GeneratedValue
	private Integer orderId;
	private String orderName;
	private String orderAddress;
	private Integer orderPrice;
	public Order(Integer orderId, String orderName, String orderAddress, Integer orderPrice) {
		super();
		this.orderId = orderId;
		this.orderName = orderName;
		this.orderAddress = orderAddress;
		this.orderPrice = orderPrice;
	}
	public Order() {
		super();
	}
	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", orderName=" + orderName + ", orderAddress=" + orderAddress
				+ ", orderPrice=" + orderPrice + "]";
	}
	public Integer getOrderId() {
		return orderId;
	}
	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}
	public String getOrderName() {
		return orderName;
	}
	public void setOrderName(String orderName) {
		this.orderName = orderName;
	}
	public String getOrderAddress() {
		return orderAddress;
	}
	public void setOrderAddress(String orderAddress) {
		this.orderAddress = orderAddress;
	}
	public Integer getOrderPrice() {
		return orderPrice;
	}
	public void setOrderPrice(Integer orderPrice) {
		this.orderPrice = orderPrice;
	}
	

}
