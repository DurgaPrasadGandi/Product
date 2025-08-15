package com.order.commom.api;

import com.order.entity.Order;

public class TransactionRequest {
  private Payment payment;
  private Order order;
public TransactionRequest(Payment payment, Order order) {
	super();
	this.payment = payment;
	this.order = order;
}
public TransactionRequest() {
	super();
}
public Payment getPayment() {
	return payment;
}
public void setPayment(Payment payment) {
	this.payment = payment;
}
public Order getOrder() {
	return order;
}
public void setOrder(Order order) {
	this.order = order;
}
@Override
public String toString() {
	return "TransactionRequest [payment=" + payment + ", order=" + order + "]";
}
  
  
}
