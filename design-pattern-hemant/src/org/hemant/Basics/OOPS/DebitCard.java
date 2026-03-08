package org.hemant.Basics.OOPS;

public class DebitCard extends Card {

	public DebitCard(String cardNo, String cardName) {
		super(cardNo, cardName);
	}

	@Override
	public void Pay() {
		System.out.println("Making payment via debit card " + cardNo);
		
	}

}
