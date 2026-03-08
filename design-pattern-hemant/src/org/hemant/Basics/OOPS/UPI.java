package org.hemant.Basics.OOPS;

public class UPI implements PaymentMethod {
	
	String upiId;
	
	public UPI(String upiId)
	{
		this.upiId = upiId;
	}

	@Override
	public void Pay() {
		// TODO Auto-generated method stub
		System.out.println("Making payment via UPI Id " + upiId);
	}

}
