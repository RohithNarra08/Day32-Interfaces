package com.interfaces;

import java.util.Scanner;
import java.lang.*;
public class MainPayment {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		PayPal pp=new PayPal();
		for(int i=0;i<n;i++) {
			String cmd=sc.next();
			double amount=sc.nextDouble();
			
			if(cmd.equalsIgnoreCase("process")) {
				pp.process(amount);
			}else {
				pp.refund(amount);
			}
		}
		System.out.printf("Balance :%.2f",pp.balance);
	}

}
