package com.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.order.commom.api.Payment;
import com.order.commom.api.TransactionRequest;
import com.order.commom.api.TransactionResponse;
import com.order.entity.Order;
import com.order.repository.OrderRepository;

@Service
public class OrderService {
	@Autowired
	private OrderRepository repo;
	
	@Autowired
	private RestTemplate template;
	
	
	
	public TransactionResponse bookOrder(TransactionRequest request) {
		String url="http://Payment/payment/doPayment";
		String response="";
		
		Order order=request.getOrder();
		Payment payment=request.getPayment();
		payment.setOrderId(order.getOrderId());
		payment.setAmount(order.getOrderPrice());
		
		
		Payment paymentresponse=template.postForObject(url,payment,Payment.class);
		response=paymentresponse.getPaymentstatus().equals("success")?"Payment Got sucessfull":"Payment got denied";
		repo.save(order);
		return new TransactionResponse(order,paymentresponse.getPaymentTransaction(),paymentresponse.getAmount(),response);
		
}

}
