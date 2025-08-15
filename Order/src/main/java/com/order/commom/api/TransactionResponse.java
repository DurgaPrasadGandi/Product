package com.order.commom.api;

import com.order.entity.Order;

public class TransactionResponse {
   private Order order;
   private String transactionId;
   private Integer amount;
   private String message;
public TransactionResponse(Order order, String transactionId, Integer amount, String message) {
	super();
	this.order = order;
	this.transactionId = transactionId;
	this.amount = amount;
	this.message = message;
}
public TransactionResponse() {
	super();
}
public Order getOrder() {
	return order;
}
public void setOrder(Order order) {
	this.order = order;
}
public String getTransactionId() {
	return transactionId;
}
public void setTransactionId(String transactionId) {
	this.transactionId = transactionId;
}
public Integer getAmount() {
	return amount;
}
public void setAmount(Integer amount) {
	this.amount = amount;
}
public String getMessage() {
	return message;
}
public void setMessage(String message) {
	this.message = message;
}
@Override
public String toString() {
	return "TransactionResponse [order=" + order + ", transactionId=" + transactionId + ", amount=" + amount
			+ ", message=" + message + "]";
}

   
}
