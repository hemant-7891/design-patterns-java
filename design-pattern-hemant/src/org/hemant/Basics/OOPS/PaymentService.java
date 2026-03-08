package org.hemant.Basics.OOPS;

import java.util.HashMap;

public class PaymentService {
	
	HashMap<String, PaymentMethod> paymentMethods;
	
	public PaymentService() {
		this.paymentMethods = new HashMap<String, PaymentMethod>();
	}
	
	public void addPayment(String name, PaymentMethod paymentMethod)
	{
		paymentMethods.put(name, paymentMethod);
	}
	
	public void makePayment(String name)
	{
		PaymentMethod pm = paymentMethods.get(name);
		pm.Pay();
	}

}
