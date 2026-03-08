package org.hemant.Basics.OOPS;

public class Client {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PaymentService ps = new PaymentService();
		ps.addPayment("HemantDebitCard", new DebitCard("123456", "Debit Card"));
		ps.addPayment("HemantCreditCard", new CreditCard("789", "Credit Card"));
		ps.addPayment("HemantUPI", new UPI("123456789"));
		
		ps.makePayment("HemantDebitCard");
	}
}
