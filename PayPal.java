package com.interfaces;

public class PayPal implements PaymentProcessor{
	double balance=0;

	@Override
	public void process(double amount) {
		balance +=amount;
		
	}

	@Override
	public void refund(double amount) {
		balance -=amount;
		
	}

}
