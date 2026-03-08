package org.hemant.Basics.OOPS;

abstract public class Card implements PaymentMethod {
	protected String cardNo;
	protected String cardName;
	
	public Card(String cardNo, String cardName) {
		this.cardNo = cardNo;
		this.cardName = cardName;
	}
	
	public String getName() {
		return cardName;
	}
	
	public String getNo() {
		return cardNo;
	}
}
