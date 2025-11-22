package com.interfaces;

import java.util.Scanner;

public class CheckerMain {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the password: ");
		String password=sc.nextLine();
		PassworChecker pc=new Checker();
		System.out.println(pc.checklength(password));
		System.out.println(pc.checkcomplexity(password));
		sc.close();
		

	}

}
