package org.hemant.Basics.OOPS;

public class CreditCard extends Card {

	public CreditCard(String cardNo, String cardName) {
		super(cardNo, cardName);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void Pay() {
		System.out.println("Making payment via Credit Card " + cardNo);
		
	}

}
